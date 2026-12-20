package com.dailyplanner.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

/** 기기 알람(AlarmManager)에 일정 알림을 등록/해제합니다. */
final class Scheduler {

    private static final String PREF = "alarms";
    private static final String KEY = "json";

    private Scheduler() {}

    /** 새 알람 목록으로 교체합니다. 이전 알람은 모두 취소합니다. */
    static synchronized void schedule(Context c, String json) {
        SharedPreferences p = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        cancelAll(c, p.getString(KEY, "[]"));
        p.edit().putString(KEY, json).apply();
        setAll(c, json);
    }

    /** 재부팅 후 저장된 알람을 다시 등록합니다. */
    static synchronized void rescheduleStored(Context c) {
        SharedPreferences p = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        setAll(c, p.getString(KEY, "[]"));
    }

    private static PendingIntent pending(Context c, int id, String title, String body) {
        Intent i = new Intent(c, AlarmReceiver.class);
        i.putExtra("id", id);
        i.putExtra("title", title);
        i.putExtra("body", body);
        return PendingIntent.getBroadcast(c, id, i,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    private static void setAll(Context c, String json) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        long now = System.currentTimeMillis();
        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                long at = o.getLong("at");
                if (at <= now) continue;
                int id = o.getInt("id");
                PendingIntent pi = pending(c, id, o.optString("title"), o.optString("body"));
                try {
                    am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                } catch (SecurityException e) {
                    am.set(AlarmManager.RTC_WAKEUP, at, pi);
                }
            }
        } catch (Exception ignored) {
        }
    }

    private static void cancelAll(Context c, String json) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                PendingIntent pi = pending(c, o.getInt("id"), "", "");
                am.cancel(pi);
                pi.cancel();
            }
        } catch (Exception ignored) {
        }
    }
}
