package com.codemapper.analysis.collectors

import KotlinLexer
import KotlinParser
import com.codemapper.analysis.model.*
import com.codemapper.analysis.visitors.KotlinClassVisitor
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import java.nio.file.Files
import java.nio.file.Path

class KotlinAntlrCollector {

    fun parseFile(file: Path): List<ClassInfo> {
        return try {
            // 1) Ler arquivo
            val content = Files.readString(file)

            // 2) Setup ANTLR4 Parser
            val lexer = KotlinLexer(CharStreams.fromString(content))
            val tokens = CommonTokenStream(lexer)
            val parser = KotlinParser(tokens)
            val tree = parser.kotlinFile()

            // 3) Usar visitor para extrair classes
            val visitor = KotlinClassVisitor(file.toString())
            visitor.visit(tree)
            
            visitor.getClasses()
        } catch (e: Exception) {
            // Fallback: retorna informação básica do arquivo
            val fileName = file.fileName.toString().removeSuffix(".kt")
            val fallbackClass = ClassInfo(
                name = fileName,
                packageName = null,
                filePath = file.toString(),
                methods = emptyList(),
                fields = emptyList(),
                imports = emptyList()
            )
            listOf(fallbackClass)
        }
    }
}