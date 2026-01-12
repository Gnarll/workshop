plugins {
    id("base-android-plugin")
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.feature2"
    buildFeatures {
        compose = true
    }
}

dependencies {
    api(projects.core)
}