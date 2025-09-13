package com.codemapper.api

import com.codemapper.analysis.CodeAnalyzer
import com.codemapper.analysis.ProjectAnalysisResult
import com.codemapper.fs.ProjectScanner
import com.codemapper.fs.ProjectStats
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable
import java.nio.file.Paths
import kotlin.io.path.exists
import kotlin.io.path.isDirectory

fun Route.analysisRoutes() {
    route("/api") {
        /**
         * Get path que o front envia
         */
        get("/analyze") {
            val projectPath = call.request.queryParameters["path"]
            if (projectPath.isNullOrBlank()) {
                call.respond(
                    HttpStatusCode.BadRequest, 
                    ErrorResponse("Query parameter 'path' é obrigatório")
                )
                return@get
            }

            try {
                val path = Paths.get(projectPath)
                if (!path.exists()) {
                    call.respond(
                        HttpStatusCode.NotFound,
                        ErrorResponse("Caminho não encontrado: $projectPath")
                    )
                    return@get
                }

                if (!path.isDirectory()) {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        ErrorResponse("O caminho deve ser um diretório: $projectPath")
                    )
                    return@get
                }
                /**
                 * enviando o path para o analyze
                 */
                val analyzer = CodeAnalyzer()
                val result = analyzer.analyzeProject(path)

                call.respond(
                    HttpStatusCode.OK,
                    AnalysisResponse(
                        success = true,
                        message = "Análise concluída com sucesso",
                        data = result
                    )
                )
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    ErrorResponse("Erro interno: ${e.message}")
                )
            }
        }

        get("/analyze/stats") {
            val projectPath = call.request.queryParameters["path"]
            if (projectPath.isNullOrBlank()) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse("Query parameter 'path' é obrigatório")
                )
                return@get
            }

            try {
                val path = Paths.get(projectPath)
                if (!path.exists() || !path.isDirectory()) {
                    call.respond(
                        HttpStatusCode.NotFound,
                        ErrorResponse("Caminho inválido: $projectPath")
                    )
                    return@get
                }

                val stats = ProjectScanner.getProjectStats(path)
                call.respond(
                    HttpStatusCode.OK,
                    StatsResponse(
                        success = true,
                        message = "Estatísticas coletadas com sucesso",
                        data = stats
                    )
                )
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    ErrorResponse("Erro interno: ${e.message}")
                )
            }
        }
    }
}

@Serializable
data class AnalysisResponse(
    val success: Boolean,
    val message: String,
    val data: ProjectAnalysisResult
)

@Serializable
data class StatsResponse(
    val success: Boolean,
    val message: String,
    val data: ProjectStats
)

@Serializable
data class ErrorResponse(
    val error: String
)