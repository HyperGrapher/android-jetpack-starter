# Android Jetpack Starter

A reusable native Android foundation built with Kotlin, Jetpack Compose, and Material 3. It starts with a dark theme and splash screen, an editable app mark, English and German resources, a five-tab Navigation 3 shell, screenshot tests, and GitHub Actions CI.

## First use

1. Rename the repository and update rootProject.name in settings.gradle.kts.
2. Set the launcher label in app/src/main/res/values/strings.xml and set appId in gradle.properties to your application ID.
3. Edit the five sample destinations in feature/home, feature/search, feature/activity, feature/saved, and feature/profile. Rename modules or replace them as the product takes shape.
4. Update English and German strings together. The locale list is in app/src/main/res/xml/locales_config.xml, and the supported Android resource locales are set in app/build.gradle.kts.
5. Customize the app mark in art/source/app-mark.svg and the matching Android vector resources in app/src/main/res/drawable. Adjust the palette and type in core/designsystem.

The Kotlin namespace starts at com.example.starter. It can remain while you prototype; before publishing, use Android Studio's package refactor to replace it with your own namespace and update the base package in build-logic/convention/src/main/kotlin/Conventions.kt and app/proguard-rules.pro.

## Project layout

- app: application entry point, navigation shell, launcher/splash resources, and shell screenshot tests.
- core/common: shared result, clock, and dispatcher abstractions.
- core/model: navigation keys and shared models.
- core/designsystem: theme tokens, icons, and floating tab bar.
- core/ui: shared placeholder and screen helpers.
- core/testing: screenshot fixtures, test clock, and localization checks.
- feature/*: one independently navigable destination per feature module.
- build-logic: convention plugins shared by modules.
- config: static analysis configuration.
- docs: project setup, design overview, planning, progress, and prompt templates.
- art: editable visual source assets.

## Build and checks

Use Android Studio with JDK 21, or run these from the repository root:

- ./gradlew assembleDebug builds the app.
- ./gradlew ciCheck runs format checks, static analysis, Android lint, unit tests, screenshot comparison, and string-resource checks.
- ./gradlew :app:recordRoborazziDebug records updated shell screenshot baselines.

The GitHub Actions workflow runs CI for pushes and pull requests and uploads the debug APK and reports as artifacts. To refresh screenshots without a local Android SDK, run the workflow manually with record_screenshots enabled, download its screenshots artifact, and replace app/screenshots.

The app supports Android 8.0 and newer. See docs/design/00-overview.md and CLAUDE.md for architecture and customization details.
