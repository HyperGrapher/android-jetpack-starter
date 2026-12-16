plugins {
    id("starter.android.library")
    id("starter.android.compose")
}

dependencies {
    implementation(project(":core:designsystem"))
    implementation(libs.androidx.compose.material3)
}
