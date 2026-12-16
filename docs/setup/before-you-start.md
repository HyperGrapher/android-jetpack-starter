# Before you start

## Local development

1. Install Android Studio with a JDK 21 runtime.
2. Open this repository and let Android Studio install the SDK platform and build tools required by the Gradle configuration.
3. Run ./gradlew assembleDebug from the repository root.
4. Install the resulting app/build/outputs/apk/debug APK on a device or emulator running Android 8.0 or newer.

The project builds without API keys or service credentials. Add external services only when the app needs them, and load credentials from local properties or GitHub Actions secrets rather than committing them.

## Make the template yours

- Rename the repository and the root project name in settings.gradle.kts.
- Change appId in gradle.properties to a unique application ID.
- Set the launcher label in app/src/main/res/values/strings.xml.
- Choose the shipped locales in app/src/main/res/xml/locales_config.xml, app/build.gradle.kts, and core/testing StringResourcesTest.
- Rename or replace the five sample feature modules and update the shell, navigation keys, icons, strings, and screenshot cases together.
- Update the app mark and design tokens.

## GitHub Actions

The Android CI workflow runs on pushes to main or master, pull requests to those branches, and manual dispatch. It runs ciCheck and assembleDebug, then uploads the APK and reports as workflow artifacts. To regenerate screenshot goldens without a local SDK, dispatch the workflow with record_screenshots enabled; download the screenshots artifact and copy its images into app/screenshots.

## Optional release signing

Debug builds need no secrets. If the project later creates distributable release builds, configure the signing values as GitHub Actions secrets or local environment variables. Never add a keystore or its passwords to the repository.
