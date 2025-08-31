package com.codemapper.fs

import java.nio.file.*
import kotlin.streams.toList
import kotlinx.serialization.Serializable

object ProjectScanner {
    private val ignoreDirs = setOf(
        "build", "out", ".git", ".gradle", "node_modules", ".idea", 
        "target", "dist", "coverage", ".nyc_output", "bin", "obj",
        ".vscode", ".vs", "packages", "bower_components"
    )

    private val ignoreFiles = setOf(
        ".gitignore", ".gitattributes", ".editorconfig", ".env",
        "package-lock.json", "yarn.lock", "composer.lock"
    )

    fun findCodeFiles(
        root: Path, 
        extensions: Set<String> = setOf("java", "kt", "js", "ts", "py", "cpp", "c", "h", "cs")
    ): List<Path> {
        require(Files.exists(root)) { "Path não existe: $root" }
        require(Files.isDirectory(root)) { "Path não é diretório: $root" }

        return try {
            Files.walk(root).use { stream ->
                stream.filter { path ->
                    val fileName = path.fileName?.toString() ?: ""
                    val extension = fileName.substringAfterLast('.', "")
                    
                    Files.isRegularFile(path) &&
                    extension.lowercase() in extensions.map { it.lowercase() } &&
                    !ignoreFiles.contains(fileName) &&
                    !path.hasIgnoredParent()
                }.toList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun findJavaFiles(root: Path): List<Path> = findCodeFiles(root, setOf("java"))
    
    fun findKotlinFiles(root: Path): List<Path> = findCodeFiles(root, setOf("kt"))

    private fun Path.hasIgnoredParent(): Boolean {
        var current: Path? = this.parent
        while (current != null) {
            val dirName = current.fileName?.toString()
            if (dirName != null && ignoreDirs.contains(dirName)) {
                return true
            }
            current = current.parent
        }
        return false
    }

    fun getProjectStats(root: Path): ProjectStats {
        val allFiles = findCodeFiles(root)
        val filesByExtension = allFiles.groupBy { path ->
            path.fileName?.toString()?.substringAfterLast('.', "") ?: "unknown"
        }

        return ProjectStats(
            totalFiles = allFiles.size,
            filesByExtension = filesByExtension.mapValues { it.value.size },
            totalDirectories = countDirectories(root)
        )
    }

    private fun countDirectories(root: Path): Int {
        return try {
            Files.walk(root).use { stream ->
                stream.filter { path ->
                    Files.isDirectory(path) && !path.hasIgnoredParent()
                }.count().toInt()
            }
        } catch (e: Exception) {
            0
        }
    }
}

@Serializable
data class ProjectStats(
    val totalFiles: Int,
    val filesByExtension: Map<String, Int>,
    val totalDirectories: Int
)