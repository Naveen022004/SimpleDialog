# SimpleDialog

A small Android application demonstrating a custom dialog built with **Jetpack Compose** and **Material 3**.

## Features

- Single-screen Compose application.
- Custom dialog implemented with the Compose `Dialog` API.
- Dismissal through the Close action or the dialog's standard dismiss request.
- Material 3 color scheme with light, dark, and Android 12+ dynamic color support.
- Instrumented UI test for opening and closing the dialog.

## Tech stack

- Kotlin
- AndroidX Activity Compose
- Jetpack Compose UI
- Material 3
- Gradle Version Catalog

## Requirements

- Android Studio with a compatible Android Gradle Plugin.
- JDK 17 for the configured Android Gradle Plugin.
- Android SDK platform and build tools required by the project (compile SDK 37).

## Build

On macOS/Linux:

```bash
./gradlew test
./gradlew lint
./gradlew assembleDebug
./gradlew bundleRelease
```

On Windows PowerShell:

```powershell
.\gradlew.bat test
.\gradlew.bat lint
.\gradlew.bat assembleDebug
.\gradlew.bat bundleRelease
```

The debug APK is generated at:

`app/build/outputs/apk/debug/app-debug.apk`

The release Android App Bundle is generated under:

`app/build/outputs/bundle/release/`

## Run UI tests

Connect an Android device with USB debugging enabled or start an emulator, then run:

```bash
./gradlew connectedDebugAndroidTest
```

## Project structure

```text
app/src/main/java/com/example/simpledialog/
├── MainActivity.kt                 # Android launcher activity
├── HomeScreen.kt                   # Main Compose screen and dialog state
└── ui/
    ├── components/
    │   └── BasicDialog.kt          # Reusable dialog UI
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

## License

No license has been specified yet. Contact the repository owner before reusing this project.
