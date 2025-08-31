package com.codemapper.analysis.model

import kotlinx.serialization.Serializable

@Serializable
data class ClassInfo(
    val name: String,
    val packageName: String?,
    val filePath: String,
    val methods: List<MethodInfo>,
    val fields: List<FieldInfo>,
    val imports: List<String>,
    val modifiers: List<String> = emptyList(),
    val linesOfCode: Int? = null,
    val superclass: String? = null,
    val interfaces: List<String> = emptyList()
)

@Serializable
data class MethodInfo(
    val name: String,
    val returnType: String?,
    val parameters: List<ParameterInfo>,
    val modifiers: List<String> = emptyList(),
    val linesOfCode: Int? = null
)

@Serializable
data class ParameterInfo(
    val name: String,
    val type: String?
)

@Serializable
data class FieldInfo(
    val name: String,
    val type: String?,
    val modifiers: List<String> = emptyList()
)