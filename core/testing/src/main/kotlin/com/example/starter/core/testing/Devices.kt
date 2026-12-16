package com.example.starter.core.testing

/** Screen configurations used by the committed screenshot baselines. */
enum class ScreenshotDevice(
    val id: String,
    val qualifiers: String,
) {
    /** Compact layout for checking small-screen behavior. */
    Small("small", "w360dp-h640dp-xxxhdpi"),

    /** Common modern phone layout. */
    Modern("modern", "w411dp-h891dp-xxhdpi"),
}

enum class ScreenshotLocale(
    val id: String,
) {
    En("en"),
    De("de"),
}
