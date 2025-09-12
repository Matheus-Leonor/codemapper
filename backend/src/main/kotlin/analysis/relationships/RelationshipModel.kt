package com.codemapper.analysis.relationships

import kotlinx.serialization.Serializable

@Serializable
data class ClassRelationship(
    val fromClass: String,
    val toClass: String,
    val relationshipType: RelationshipType,
    val details: RelationshipDetails
)

@Serializable
enum class RelationshipType {
    // Estruturais (ANTLR consegue direto)
    EXTENDS,           // class A : B
    IMPLEMENTS,        // class A : Interface
    IMPORTS,           // import com.example.A
    
    // Composição/Agregação (ANTLR + análise)
    COMPOSITION,       // private val field: Type
    AGGREGATION,       // parameter: Type
    ASSOCIATION,       // usa temporariamente
    
    // Chamadas (ANTLR + extensões)
    METHOD_CALL,       // obj.method()
    STATIC_CALL,       // Class.staticMethod()
    CONSTRUCTOR_CALL,  // Type()
    
    // Dependências (inferidas)
    DEPENDENCY,        // DI patterns
    USES,             // usa indiretamente
    
    // Genéricos
    GENERIC_PARAMETER, // List<T>
    GENERIC_BOUND      // T : SomeClass
}

@Serializable
data class RelationshipDetails(
    val sourceLocation: SourceLocation,
    val confidence: Float, // 0.0 a 1.0 (quão certo estamos)
    val description: String,
    val additionalInfo: Map<String, String> = emptyMap()
)

@Serializable
data class SourceLocation(
    val filePath: String,
    val startLine: Int,
    val endLine: Int,
    val context: String // Trecho do código
)

@Serializable
data class RelationshipGraph(
    val relationships: List<ClassRelationship>,
    val classes: List<String>,
    val statistics: RelationshipStatistics
)

/**
 * O que é o RelationshipGraph
 *
 * Pensa nele como:
 *
 * Nodos (nodes) = classes encontradas (classes: List<String>)
 *
 * Arestas (edges) = relações entre classes (relationships: List<ClassRelationship>)
 *
 * Métricas = estatísticas extras (statistics)
 *
 * É o formato universal que conecta backend → frontend.
 */
@Serializable
data class RelationshipStatistics(
    val totalRelationships: Int,
    val relationshipsByType: Map<RelationshipType, Int>,
    val mostConnectedClasses: List<Pair<String, Int>>,
    val packageCoupling: Map<String, List<String>>
)
