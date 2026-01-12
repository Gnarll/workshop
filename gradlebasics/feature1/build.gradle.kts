import com.android.build.gradle.internal.tasks.factory.dependsOn
import com.example.gradle_basics.tasks.HelloTask
import com.example.gradle_basics.tasks.UsernameTask

plugins {
    id("base-android-plugin")
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.feature1"
    buildFeatures {
        compose = true
    }
}

dependencies {
    api(projects.core)
}

val usernameTask = tasks.register<UsernameTask>("username") {
    file.set(File("${project.layout.buildDirectory.get()}/Username.txt"))
}
val helloTask = tasks.register<HelloTask>("hello") {
    file.set(usernameTask.get().file)
}

helloTask.dependsOn(usernameTask)
