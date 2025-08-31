package com.codemapper.analysis.collectors

import com.codemapper.analysis.model.*
import java.nio.file.Files
import java.nio.file.Path

class JavaAntlrCollector {

    fun parseFile(file: Path) : List<ClassInfo> {
        return try {
            // 1) Ler arquivo
            val content = Files.readString(file)

            // 2) Setup ANT
            val fileName = file.fileName.toString()

            val classInfo = ClassInfo(
                name = fileName.removeSuffix(".java"),
                packageName = extractPackageName(content),
                filePath = file.toString(),
                methods = extractMethods(content),
                fields = extractFields(content),
                imports = extractImports(content)
            )
            listOf(classInfo)
        } catch ( e: Exception) {
            emptyList()
        }
    }

    private fun extractPackageName(content: String): String? {
        val packageRegex = Regex("""package\s+([\w.]+)\s*;""")
        return packageRegex.find(content)?.groupValues?.get(1)
    }

    private fun extractImports(content: String): List<String> {
        val importRegex = Regex("""import\s+([\w.*]+)\s*;""")
        return importRegex.findAll(content).map { it.groupValues[1] }.toList()
    }

    private fun extractMethods(content: String): List<MethodInfo> {
        val methodRegex = Regex("""(public|private|protected)?\s*(static)?\s*(\w+)\s+(\w+)\s*\([^)]*\)\s*\{""")
        return methodRegex.findAll(content).map { match ->
            MethodInfo(
                name = match.groupValues[4],
                returnType = match.groupValues[3].takeIf { it != "void" },
                parameters = emptyList()
            )
        }.toList()
    }

    private fun extractFields(content: String): List<FieldInfo> {
        val fieldRegex = Regex("""(public|private|protected)?\s*(static|final)?\s*(\w+)\s+(\w+)\s*[=;]""")
        return fieldRegex.findAll(content).map { match ->
            FieldInfo(
                name = match.groupValues[4],
                type = match.groupValues[3]
            )
        }.toList()
    }
}

