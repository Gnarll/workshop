package com.example.gradle_basics.tasks

import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.TaskAction

abstract class HelloTask() : DefaultTask() {

    @get:InputFile
    abstract val file: RegularFileProperty

    @TaskAction
    fun execute() {
        println("Hello, ${file.get().asFile.readText()}")
    }
}