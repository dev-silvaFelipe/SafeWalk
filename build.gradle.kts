// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.ksp) apply false
}

// Move build directories outside OneDrive to prevent Windows/OneDrive file locking errors
val localBuildRoot: String = System.getenv("LOCALAPPDATA")
    ?: System.getProperty("java.io.tmpdir")

layout.buildDirectory.set(file("$localBuildRoot/AndroidBuilds/${rootProject.name}/root"))

subprojects {
    layout.buildDirectory.set(file("$localBuildRoot/AndroidBuilds/${rootProject.name}/${project.name}"))
}