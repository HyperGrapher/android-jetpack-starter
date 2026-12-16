plugins {
    id("starter.android.library")
    id("starter.android.compose")
}

dependencies {
    implementation(libs.androidx.compose.material3)
    // The default tab icons use Material's extended icon set.
    implementation(libs.androidx.compose.material.icons.extended)
}
