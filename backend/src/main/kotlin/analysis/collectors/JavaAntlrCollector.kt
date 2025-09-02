package com.codemapper.analysis.collectors

import Java9Lexer
import Java9Parser
import com.codemapper.analysis.model.*
import com.codemapper.analysis.visitors.JavaClassVisitor
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import java.nio.file.Files
import java.nio.file.Path

class JavaAntlrCollector {

    fun parseFile(file: Path): List<ClassInfo> {
        return try {
            // 1) Ler arquivo
            val content = Files.readString(file)

            // 2) Setup ANTLR4 Parser
            val lexer = Java9Lexer(CharStreams.fromString(content))
            val tokens = CommonTokenStream(lexer)
            val parser = Java9Parser(tokens)
            val tree = parser.compilationUnit()

            // 3) Usar visitor para extrair classes
            val visitor = JavaClassVisitor(file.toString())
            visitor.visit(tree)
            
            visitor.getClasses()
        } catch (e: Exception) {
            // Fallback: retorna informação básica do arquivo
            val fileName = file.fileName.toString().removeSuffix(".java")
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

