package com.example.gradle_basics.tasks

import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction

abstract class UsernameTask : DefaultTask() {

    @get:OutputFile
    abstract val file: RegularFileProperty

    @TaskAction
    fun execute() {
        val userName = "User${(1..1000).random()}"
        file.get().asFile.writeText(userName)
    }
}