package com.codemapper.analysis

import com.codemapper.analysis.collectors.JavaAntlrCollector
import com.codemapper.analysis.collectors.KotlinAntlrCollector
import com.codemapper.analysis.model.*
import com.codemapper.analysis.relationships.KotlinRelationshipAnalyzer
import com.codemapper.analysis.relationships.RelationshipGraph
import com.codemapper.fs.ProjectScanner
import com.codemapper.fs.ProjectStats
import kotlinx.coroutines.*
import kotlinx.serialization.Serializable
import java.nio.file.Path
import java.util.concurrent.Semaphore

class CodeAnalyzer(
    private val concurrency: Int = Runtime.getRuntime().availableProcessors()
) {
    private val javaCollector = JavaAntlrCollector()
    private val kotlinCollector = KotlinAntlrCollector()
    private val relationshipAnalyzer = KotlinRelationshipAnalyzer()

    suspend fun analyzeFiles(files: List<Path>): AnalysisResult = coroutineScope {
        val semaphore = Semaphore(concurrency)
        val results = mutableListOf<ClassInfo>()
        val errors = mutableListOf<AnalysisError>()
        
        val jobs = files.map { file ->
            async(Dispatchers.IO) {
                semaphore.acquire()
                try {
                    when (file.toString().substringAfterLast('.').lowercase()) {
                        "java" -> javaCollector.parseFile(file)
                        "kt" -> kotlinCollector.parseFile(file)
                        else -> emptyList()
                    }
                } catch (e: Exception) {
                    errors.add(AnalysisError(file.toString(), e.message ?: "Unknown error"))
                    emptyList()
                } finally {
                    semaphore.release()
                }
            }
        }

        jobs.awaitAll().forEach { classList ->
            results.addAll(classList)
        }

        // Analisar relacionamentos após coletar todas as classes
        val relationships = relationshipAnalyzer.analyzeRelationships(
            classes = results.toList(),
            projectPath = files.firstOrNull()?.parent ?: Path.of(".")
        )

        AnalysisResult(
            classes = results.toList(),
            totalFiles = files.size,
            successfulFiles = files.size - errors.size,
            errors = errors.toList(),
            metrics = calculateMetrics(results),
            relationships = relationships
        )
    }

    suspend fun analyzeProject(projectPath: Path): ProjectAnalysisResult = coroutineScope {
        val scanner = ProjectScanner
        val allFiles = scanner.findCodeFiles(projectPath, setOf("java", "kt"))
        val projectStats = scanner.getProjectStats(projectPath)
        
        val analysisResult = analyzeFiles(allFiles)
        
        ProjectAnalysisResult(
            projectPath = projectPath.toString(),
            projectStats = projectStats,
            analysisResult = analysisResult
        )
    }

    private fun calculateMetrics(classes: List<ClassInfo>): CodeMetrics {
        val totalMethods = classes.sumOf { it.methods.size }
        val totalFields = classes.sumOf { it.fields.size }
        val totalImports = classes.sumOf { it.imports.size }
        
        val methodsPerClass = if (classes.isNotEmpty()) totalMethods.toDouble() / classes.size else 0.0
        val fieldsPerClass = if (classes.isNotEmpty()) totalFields.toDouble() / classes.size else 0.0
        
        val packageDistribution = classes.groupBy { it.packageName ?: "default" }
            .mapValues { it.value.size }
        
        return CodeMetrics(
            totalClasses = classes.size,
            totalMethods = totalMethods,
            totalFields = totalFields,
            totalImports = totalImports,
            averageMethodsPerClass = methodsPerClass,
            averageFieldsPerClass = fieldsPerClass,
            packageDistribution = packageDistribution,
            classesWithSuperclass = classes.count { it.superclass != null },
            classesWithInterfaces = classes.count { it.interfaces.isNotEmpty() }
        )
    }
}

@Serializable
data class AnalysisResult(
    val classes: List<ClassInfo>,
    val totalFiles: Int,
    val successfulFiles: Int,
    val errors: List<AnalysisError>,
    val metrics: CodeMetrics,
    val relationships: RelationshipGraph
)

@Serializable
data class ProjectAnalysisResult(
    val projectPath: String,
    val projectStats: ProjectStats,
    val analysisResult: AnalysisResult
)

@Serializable
data class AnalysisError(
    val filePath: String,
    val message: String
)

@Serializable
data class CodeMetrics(
    val totalClasses: Int,
    val totalMethods: Int,
    val totalFields: Int,
    val totalImports: Int,
    val averageMethodsPerClass: Double,
    val averageFieldsPerClass: Double,
    val packageDistribution: Map<String, Int>,
    val classesWithSuperclass: Int,
    val classesWithInterfaces: Int
)