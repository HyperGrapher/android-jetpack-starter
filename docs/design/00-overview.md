# Architecture overview

This template uses a small multi-module Android structure intended to grow with an app.

## App shell

The app module owns MainActivity, the Navigation 3 host, and the five-tab shell. Each tab has a root NavKey in core/model and a feature module that registers its entry point. TabNavigator keeps a separate back stack per tab:

- Choosing a different tab restores its previous stack.
- Choosing the selected tab again returns it to its root.
- Back pops the current stack.
- Back at a non-Home root returns to Home; Back at Home exits the app.

The floating bottom bar is drawn over screen content. Scrollable screens should use AppTabBarDefaults.contentBottomPadding so their last item can scroll above it.

## Modules

- core/common contains small platform-independent helpers.
- core/model contains navigation keys and shared models.
- core/designsystem contains the dark Material 3 theme, tokens, icons, and tab bar.
- core/ui contains reusable screen helpers.
- core/testing contains screenshot fixtures and string-resource checks.
- feature modules contain destinations and their app-specific UI.
- app composes the modules and controls application-level navigation.

Convention plugins in build-logic/convention configure Android SDK levels, Compose, Hilt, and screenshot tests consistently. Add a module by including it in settings.gradle.kts, applying the appropriate convention plugin, and wiring it into the app when needed.

## Theme and launch

The default theme is dark-only with a near-black background and rose/violet accents. Android's splash screen uses the same dark window background and the generic app mark. The starter mark is a simple vector that can be replaced in art/source and app/src/main/res/drawable.

## Languages

English is the default resource set in values; German resources live in values-de. The app declares those supported locales for per-app language settings. Keep resource names and placeholders aligned across all supported languages. StringResourcesTest checks the English/German key sets and placeholders.

## Screenshot testing

MainShellScreenshotTest captures each tab at a compact and a common phone size in English and German. Goldens live in app/screenshots. Run the app's recordRoborazziDebug task after intentional UI changes, review the generated images, then commit the updated baselines.
