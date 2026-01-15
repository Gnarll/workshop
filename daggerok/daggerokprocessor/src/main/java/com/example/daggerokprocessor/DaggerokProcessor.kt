package com.example.daggerokprocessor

import com.google.devtools.ksp.processing.CodeGenerator
import com.google.devtools.ksp.processing.KSPLogger
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.processing.SymbolProcessorProvider
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.google.devtools.ksp.symbol.KSVisitorVoid
import com.google.devtools.ksp.validate

class DaggerokProcessor(
    val codeGenerator: CodeGenerator,
    val options: Map<String, String>,
    val logger: KSPLogger
) :
    SymbolProcessor {

    private val visitor = DaggerokVisitor()

    override fun process(resolver: Resolver): List<KSAnnotated> {
        val childGeneratorSymbols =
            resolver.getSymbolsWithAnnotation("com.example.daggerokprocessor.ChildGeneratorAnnotation")
        val nonValidSymbols = childGeneratorSymbols.filter { symbol ->
            !symbol.validate()
        }.toList()


        return nonValidSymbols
    }

    inner class DaggerokVisitor : KSVisitorVoid() {
        override fun visitClassDeclaration(
            classDeclaration: KSClassDeclaration,
            data: Unit
        ) {
        }

    }
}

class DaggerokProcessorProvider : SymbolProcessorProvider {
    override fun create(environment: SymbolProcessorEnvironment): SymbolProcessor =
        DaggerokProcessor(environment.codeGenerator, environment.options, environment.logger)
}