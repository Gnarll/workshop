package com.example.gradle_basics.plugins

import com.android.build.api.artifact.SingleArtifact
import com.android.build.api.variant.AndroidComponentsExtension
import com.example.gradle_basics.plugins.network.TelegramApi
import com.example.gradle_basics.tasks.CheckArtifactsTask
import com.example.gradle_basics.tasks.TgTask
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.provider.Property
import org.gradle.kotlin.dsl.support.uppercaseFirstChar

class TgPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val androidComponents =
            project.extensions.findByType(AndroidComponentsExtension::class.java)
                ?: throw GradleException("android gradle plugin required.")

        val telegramApi = TelegramApi(HttpClient(OkHttp))

        val ext = project.extensions.create("tg", TelegramPayload::class.java)

        println("chat id ${ext.chatId}")
        println("token ${ext.token}")

        androidComponents.onVariants { variant ->
            val apkArtifact = variant.artifacts.get(SingleArtifact.APK)

            project.tasks.register(
                "checkFor${variant.name.uppercaseFirstChar()}",
                CheckArtifactsTask::class.java
            ) {
                apkDir.set(apkArtifact)
            }

            project.tasks.register(
                "tgReportFor${variant.name.uppercaseFirstChar()}",
                TgTask::class.java, telegramApi
            ).configure {
                apkDir.set(apkArtifact)
                token.set(ext.token)
                chatId.set(ext.chatId)
            }
        }
    }
}

interface TelegramPayload {
    val token: Property<String>
    val chatId: Property<String>
}
