plugins {
    id("starter.android.library")
    id("starter.android.compose")
    id("starter.screenshot")
}

val stringResources =
    fileTree(rootDir) {
        include("**/src/main/res/values*/strings.xml")
        exclude("**/build/**")
    }

tasks.withType<Test>().configureEach {
    // The string check reads every module's strings.xml.
    systemProperty("starter.rootDir", rootDir.absolutePath)
    inputs.files(stringResources).withPropertyName("stringResources")
}

dependencies {
    api(project(":core:common"))
    implementation(project(":core:designsystem"))
    implementation(libs.androidx.compose.ui.test.junit4)
    implementation(libs.robolectric)
    implementation(libs.roborazzi)
    implementation(libs.roborazzi.compose)
    implementation(libs.junit)
}
