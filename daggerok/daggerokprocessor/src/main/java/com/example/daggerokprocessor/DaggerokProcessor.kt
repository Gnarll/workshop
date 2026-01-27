package com.example.daggerokprocessor

import com.example.daggerokprocessor.annotations.AnnotationsConstants
import com.example.daggerokprocessor.annotations.GeneratedToString
import com.google.devtools.ksp.processing.CodeGenerator
import com.google.devtools.ksp.processing.Dependencies
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.processing.SymbolProcessorProvider
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.google.devtools.ksp.symbol.KSVisitorVoid
import com.google.devtools.ksp.validate
import java.io.OutputStreamWriter

class DaggerokProcessor(
    val codeGenerator: CodeGenerator,
) :
    SymbolProcessor {

    private val visitor = DaggerokVisitor()

    override fun process(resolver: Resolver): List<KSAnnotated> {
        val childGeneratorSymbols =
            resolver.getSymbolsWithAnnotation(AnnotationsConstants.map[GeneratedToString::class.java]!!)


        val nonValidSymbols = childGeneratorSymbols.filter { symbol ->
            !symbol.validate()
        }.toList()


        childGeneratorSymbols.filter { symbol ->
            symbol.validate() && symbol is KSClassDeclaration
        }.forEach { symbol ->
            symbol.accept(visitor, Unit)
        }

        return nonValidSymbols
    }

    inner class DaggerokVisitor : KSVisitorVoid() {
        override fun visitClassDeclaration(
            classDeclaration: KSClassDeclaration,
            data: Unit
        ) {
            val packageName = classDeclaration.packageName.asString()
            val className = classDeclaration.simpleName.asString()

            val properties = classDeclaration.getAllProperties().filter { it.validate() }.toList()

            val file = codeGenerator.createNewFile(
                dependencies = Dependencies(
                    aggregating = false,
                    classDeclaration.containingFile!!
                ),
                packageName = packageName,
                fileName = "${className}ToString"
            )

            OutputStreamWriter(file).use { writer ->
                writer.write("package $packageName\n\n")

                writer.write("fun ${className}.generatedToString(): String {\n")
                writer.write("return \"${className}(\" +\n")

                properties.forEachIndexed { index, property ->
                    val propName = property.simpleName.asString()
                    val comma = if (index < properties.size - 1) " + \", \" +" else " +"
                    writer.write("         \"$propName=\" + $propName$comma\n")
                }

                writer.write("         \")\"\n")
                writer.write("}\n")
            }
        }

    }
}

class DaggerokProcessorProvider : SymbolProcessorProvider {
    override fun create(environment: SymbolProcessorEnvironment): SymbolProcessor =
        DaggerokProcessor(environment.codeGenerator)
}