# Android Jetpack Starter: repository guide

This repository is a generic Android application starting point. It includes a dark Compose theme and splash screen, an English/German resource setup, a five-tab shell with independent back stacks, screenshot testing, and CI. Treat the product name, destinations, colors, and sample copy as defaults to replace.

## Structure

- app: Android application, entry point, app shell, and app-level screenshot tests.
- core/common: small shared types such as Outcome and Clock.
- core/model: navigation keys and models shared across features.
- core/designsystem: theme, colors, typography, spacing, icons, and floating tab bar.
- core/ui: shared screen helpers.
- core/testing: deterministic screenshot setup and localization checks.
- feature/*: feature libraries registered with Navigation 3 by the app.
- build-logic: convention plugins for consistent Android and Kotlin configuration.
- docs/design: architecture and default behavior.
- docs/setup: local development and first-run steps.
- docs/plan: optional feature plans for the app built from this template.
- docs/progress: current project status and architectural decisions.
- docs/prompts: reusable task and pull request templates.
- art: source artwork and the starter app mark.

## First customization

1. Set the repository name in settings.gradle.kts, the launcher label in app/src/main/res/values/strings.xml, and application ID in gradle.properties.
2. Choose the five tab destinations. Update feature modules, core/model navigation keys, app/src/main/kotlin/com/example/starter/StarterApp.kt, MainShell.kt, AppIcons.kt, and the matching English/German resources and screenshot cases.
3. Replace placeholder screens with app features. Keep app-specific logic in feature modules and shared UI or tokens in core.
4. Edit art/source/app-mark.svg and the vector drawables used for the launcher icon and splash.
5. Adjust colors, type, spacing, and radii in core/designsystem. Feature screens should use the shared theme tokens.
6. Keep values/ and values-de/ resource keys aligned. Update StringResourcesTest when adding a supported locale.

The default Kotlin namespace is com.example.starter, while the app ID is a single property in gradle.properties. Before publishing, refactor the namespace in Android Studio and update the base package in build-logic/convention/src/main/kotlin/Conventions.kt and app/proguard-rules.pro.

## Development

- Build/install: ./gradlew assembleDebug
- All configured checks: ./gradlew ciCheck
- Record screenshot baselines: ./gradlew :app:recordRoborazziDebug
- Screenshot output: app/screenshots

The floating tab bar reserves content space through AppTabBarDefaults.contentBottomPadding. TabNavigator keeps one stack per tab, restores a tab's stack when switching, pops the active tab to its root on a second tap, and returns to Home when Back is pressed at another tab's root.

Keep changes focused, localize user-visible text, and update screenshot goldens when the UI changes. Do not add service credentials or signing keys to the repository. Backend or release services should be introduced only when a project built from this template needs them.
