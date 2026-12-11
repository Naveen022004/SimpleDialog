# SimpleDialog

A small Android application demonstrating a basic custom dialog built with **Kotlin** and **Jetpack Compose Material 3**.

## Features

- Displays a Material 3 app bar and a centered action button.
- Opens a custom Compose `Dialog` when the button is tapped.
- Dismisses the dialog with its Close button, the system Back action, or an outside tap.
- Uses a Material 3 theme with Android 12+ dynamic colors.
- Includes an Android UI test for opening and closing the dialog.

## Technology

- Kotlin 2.2.10
- Jetpack Compose and Material 3
- Android Gradle Plugin 9.3.1
- Gradle 9.5.0 (Gradle Wrapper)
- JDK 17
- Compile SDK 36 (Android 16); minimum SDK 24

## Project structure

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/simpledialog/
│       │   │   ├── MainActivity.kt
│       │   │   └── ui/theme/
│       │   └── res/
│       ├── test/
│       └── androidTest/
│           └── java/com/example/simpledialog/SimpleDialogUiTest.kt
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── .github/workflows/android-ci.yml
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

## Run locally

1. Install Android Studio with Android SDK Platform 36 and JDK 17.
2. Clone this repository and open its root folder in Android Studio.
3. Allow Gradle to sync and install any requested SDK components.
4. Select an emulator or connected Android device and run the `app` configuration.

You can also build from a terminal in the project root:

### Windows PowerShell

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat lintDebug
.\gradlew.bat assembleDebug
.\gradlew.bat bundleRelease
```

### macOS / Linux

```bash
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
./gradlew bundleRelease
```

The debug APK is generated under `app/build/outputs/apk/debug/`. The release App Bundle is generated under `app/build/outputs/bundle/release/`. The release bundle is unsigned unless a signing configuration is added locally.

## Tests

- `testDebugUnitTest`: runs local JVM tests.
- `connectedDebugAndroidTest`: runs Compose UI tests on a connected device or emulator.

GitHub Actions runs unit tests, Android lint, debug APK and release AAB builds, and the UI test on an Android emulator for pushes and pull requests.

## Notes

The launcher activity is `com.example.simpledialog.SimpleDialog`; the manifest and Activity class must keep this name aligned. Android Studio project-local `.idea` settings and local SDK paths are intentionally excluded from version control.
