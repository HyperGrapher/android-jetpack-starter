# Decisions

## Starter defaults

- Keep a multi-module layout with core modules and one feature module per tab so projects can grow without reorganizing the app shell.
- Use Navigation 3 with a separate back stack per top-level destination.
- Start with a dark-only theme, then let each project customize its palette and typography in core/designsystem.
- Keep English and German as the example locales so localization checks work from the first feature.
- Use Robolectric and Roborazzi screenshot tests so UI baselines can be generated in CI without a physical device.
- Keep CI limited to build and verification. This template does not publish releases or deploy a backend.
