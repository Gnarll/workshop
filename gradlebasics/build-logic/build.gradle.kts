plugins {
    `kotlin-dsl`
}

gradlePlugin {
    plugins.register("tgPlugin") {
        id = "tg-plugin"
        implementationClass = "com.example.gradle_basics.plugins.TgPlugin"
    }
}

dependencies {
    implementation(libs.agp)
    implementation(libs.kotlin.gradle.plugin)
    implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))
    implementation(libs.bundles.ktor)
}