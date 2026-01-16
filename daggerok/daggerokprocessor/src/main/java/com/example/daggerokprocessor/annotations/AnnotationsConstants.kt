package com.example.daggerokprocessor.annotations

internal object AnnotationsConstants {
    val map: Map<Class<out Annotation>, String> = mapOf(
        GeneratedToString::class.java to "com.example.daggerokprocessor.annotations.GeneratedToString",
    )
}
