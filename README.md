# FF Aim Assist — Android

A standalone Android practice app with:
- 30-second tap-target reaction trainer
- Adjustable sensitivity profile helper
- Dark crimson UI

## Build an APK using GitHub (phone-friendly)
1. Create a GitHub repository.
2. Upload all files and folders from this project.
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** and run the workflow (or push to `main`).
5. When it finishes, open the workflow run and download the `FF-Aim-Assist-debug` artifact.
6. Extract the artifact ZIP to get `app-debug.apk`.

## Build locally
Requires JDK 17 and Gradle 8.9:
```bash
gradle assembleDebug
```
APK output:
`app/build/outputs/apk/debug/app-debug.apk`

## Notes
This app is an independent training and configuration helper. It does not connect to Free Fire, automate aiming, inspect game memory, or modify game files. Sensitivity values are editable starting points, not guaranteed optimal settings.
