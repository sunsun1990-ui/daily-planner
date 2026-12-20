# 하루 일정 (안드로이드 앱)

화면(`app/src/main/assets/index.html`)은 웹 화면이고, 알림은 안드로이드 알람으로 등록돼서
앱을 닫아 두거나 폰을 재부팅해도 울립니다. 앞으로 14일치 알람을 미리 등록하며,
앱을 열 때마다 새로 갱신됩니다.

## 방법 A. Android Studio로 APK 만들기
1. Android Studio를 설치하고 이 폴더(`android-planner`)를 엽니다. (File > Open)
2. 처음에는 Gradle 동기화가 끝날 때까지 기다립니다. (SDK 설치 요청이 뜨면 수락)
3. 메뉴에서 Build > Build APK(s)를 누릅니다.
4. 완료 알림의 "locate"를 누르면 `app-debug.apk`가 있습니다.
5. 이 파일을 폰으로 옮겨 설치합니다. (설정에서 "출처를 알 수 없는 앱 설치" 허용 필요)

폰을 USB로 연결하고 Run(▶) 버튼을 눌러도 바로 설치됩니다.

## 방법 B. Android Studio 없이 (GitHub 계정 필요)
1. 이 폴더 전체를 새 GitHub 저장소(main 브랜치)에 올립니다.
2. 저장소의 Actions 탭에서 "Build APK"를 실행합니다.
3. 끝나면 실행 결과 맨 아래 Artifacts에서 `daily-planner-apk`를 내려받고 압축을 풀면 `app-debug.apk`가 나옵니다.

## 설치 후
- 처음 실행할 때 알림 권한을 "허용"해 주세요.
- 배터리 절약 모드가 앱을 제한하면 알림이 늦을 수 있어요. 설정에서 이 앱의 배터리를 "제한 없음"으로 두면 안전합니다.
