# Android build environment

Use Android Studio for local development, or a CI runner with JDK 21 and the Android SDK. The Gradle wrapper downloads the pinned Gradle distribution; Android Gradle Plugin resolves the SDK platform and build tools specified in build-logic/convention.

## Commands

- ./gradlew assembleDebug builds an installable debug APK.
- ./gradlew ciCheck runs formatting, static analysis, lint, unit tests, screenshot verification, and resource checks.
- ./gradlew :app:recordRoborazziDebug records app screenshot baselines.

The project does not need a physical device to run unit or screenshot tests. Screenshot tests use Robolectric's native graphics mode.

## If a build cannot find the SDK

Open the project in Android Studio and accept the SDK setup prompt, or set ANDROID_HOME / ANDROID_SDK_ROOT to an installed Android SDK. For GitHub Actions, use an Ubuntu runner with Java 21. Keep the SDK and build tool versions in build-logic/convention rather than duplicating them in workflow files.
