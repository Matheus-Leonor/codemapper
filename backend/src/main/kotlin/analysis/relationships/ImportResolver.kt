package com.codemapper.analysis.relationships

import com.codemapper.analysis.model.ClassInfo

/**
 * Resolve imports que ANTLR4 não consegue resolver automaticamente
 * Faz mapeamento manual entre imports e classes do projeto
 */
class ImportResolver {
    
    fun resolveClass(
        className: String,
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): ClassInfo? {
        
        // 1. Tentar resolução direta por nome completo
        classIndex[className]?.let { return it }
        
        // 2. Tentar por nome simples no mesmo package
        sourceClass.packageName?.let { pkg ->
            classIndex["$pkg.$className"]?.let { return it }
        }
        
        // 3. Resolver através dos imports da classe
        val resolvedThroughImport = resolveViaImports(className, sourceClass, classIndex)
        if (resolvedThroughImport != null) return resolvedThroughImport
        
        // 4. Tentar imports com wildcard (import com.example.*)
        val resolvedViaWildcard = resolveViaWildcardImports(className, sourceClass, classIndex)
        if (resolvedViaWildcard != null) return resolvedViaWildcard
        
        // 5. Resolver classes de bibliotecas conhecidas (kotlin.*, java.*)
        val standardLibClass = resolveStandardLibraryClass(className)
        if (standardLibClass != null) return standardLibClass
        
        // 6. Busca fuzzy por nome similar
        return resolveFuzzyMatch(className, classIndex)
    }
    
    private fun resolveViaImports(
        className: String,
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): ClassInfo? {
        
        // Procurar import que termina com o nome da classe
        sourceClass.imports.forEach { import ->
            if (import.endsWith(".$className")) {
                classIndex[import]?.let { return it }
                
                // Se não está no índice, criar referência externa
                return createExternalClassReference(import, className)
            }
        }
        
        return null
    }
    
    private fun resolveViaWildcardImports(
        className: String,
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): ClassInfo? {
        
        // Procurar imports com wildcard
        sourceClass.imports.forEach { import ->
            if (import.endsWith(".*")) {
                val packageName = import.removeSuffix(".*")
                val fullClassName = "$packageName.$className"
                
                classIndex[fullClassName]?.let { return it }
                
                // Procurar no índice por classes que começam com esse package
                classIndex.keys.forEach { indexedClassName ->
                    if (indexedClassName.startsWith("$packageName.") && 
                        indexedClassName.endsWith(".$className")) {
                        return classIndex[indexedClassName]
                    }
                }
            }
        }
        
        return null
    }
    
    private fun resolveStandardLibraryClass(className: String): ClassInfo? {
        
        val standardLibraries = mapOf(
            // Kotlin standard library
            "String" to "kotlin.String",
            "Int" to "kotlin.Int", 
            "Long" to "kotlin.Long",
            "Boolean" to "kotlin.Boolean",
            "Double" to "kotlin.Double",
            "Float" to "kotlin.Float",
            "List" to "kotlin.collections.List",
            "Map" to "kotlin.collections.Map",
            "Set" to "kotlin.collections.Set",
            "MutableList" to "kotlin.collections.MutableList",
            "MutableMap" to "kotlin.collections.MutableMap",
            "MutableSet" to "kotlin.collections.MutableSet",
            "Array" to "kotlin.Array",
            "Pair" to "kotlin.Pair",
            "Triple" to "kotlin.Triple",
            "Unit" to "kotlin.Unit",
            "Nothing" to "kotlin.Nothing",
            "Any" to "kotlin.Any",
            
            // Java standard library  
            "Object" to "java.lang.Object",
            "Exception" to "java.lang.Exception",
            "RuntimeException" to "java.lang.RuntimeException",
            "Thread" to "java.lang.Thread",
            "Runnable" to "java.lang.Runnable",
            "ArrayList" to "java.util.ArrayList",
            "HashMap" to "java.util.HashMap",
            "HashSet" to "java.util.HashSet",
            
            // Common annotations
            "Override" to "kotlin.jvm.JvmOverloads", // Simplified
            "Inject" to "javax.inject.Inject",
            "Component" to "org.springframework.stereotype.Component",
            "Service" to "org.springframework.stereotype.Service",
            "Repository" to "org.springframework.stereotype.Repository"
        )
        
        standardLibraries[className]?.let { fullName ->
            return createExternalClassReference(fullName, className)
        }
        
        return null
    }
    
    private fun resolveFuzzyMatch(
        className: String,
        classIndex: Map<String, ClassInfo>
    ): ClassInfo? {
        
        // Buscar por nome similar (case insensitive)
        classIndex.values.forEach { classInfo ->
            if (classInfo.name.equals(className, ignoreCase = true)) {
                return classInfo
            }
        }
        
        // Buscar por sufixo (ex: "User" pode ser "MyUser", "TestUser")
        classIndex.values.forEach { classInfo ->
            if (classInfo.name.endsWith(className)) {
                return classInfo
            }
        }
        
        return null
    }
    
    private fun createExternalClassReference(
        fullClassName: String,
        simpleName: String
    ): ClassInfo {
        
        // Criar uma referência para classe externa (não está no projeto)
        val packageName = if (fullClassName.contains(".")) {
            fullClassName.substringBeforeLast(".")
        } else {
            null
        }
        
        return ClassInfo(
            name = simpleName,
            packageName = packageName,
            filePath = "external:$fullClassName", // Marcar como externa
            methods = emptyList(),
            fields = emptyList(),
            imports = emptyList(),
            modifiers = listOf("external"),
            superclass = null,
            interfaces = emptyList()
        )
    }
    
    /**
     * Resolve imports ambíguos usando contexto
     */
    fun resolveAmbiguousImport(
        className: String,
        context: String, // Código ao redor
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): ClassInfo? {
        
        val candidates = findCandidates(className, sourceClass, classIndex)
        
        if (candidates.size <= 1) {
            return candidates.firstOrNull()
        }
        
        // Usar contexto para desambiguar
        return disambiguateUsingContext(className, context, candidates)
    }
    
    private fun findCandidates(
        className: String,
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): List<ClassInfo> {
        
        val candidates = mutableListOf<ClassInfo>()
        
        // Todas as possíveis resoluções
        resolveClass(className, sourceClass, classIndex)?.let { candidates.add(it) }
        
        // Procurar todas as classes com nome similar
        classIndex.values.forEach { classInfo ->
            if (classInfo.name == className && classInfo !in candidates) {
                candidates.add(classInfo)
            }
        }
        
        return candidates
    }
    
    private fun disambiguateUsingContext(
        className: String,
        context: String,
        candidates: List<ClassInfo>
    ): ClassInfo? {
        
        // Regras de desambiguação baseadas no contexto:
        
        // 1. Se o contexto menciona um package específico
        candidates.forEach { candidate ->
            candidate.packageName?.let { pkg ->
                if (context.contains(pkg)) {
                    return candidate
                }
            }
        }
        
        // 2. Se o contexto sugere um tipo específico (ex: "val service:")
        if (context.contains("service", ignoreCase = true)) {
            candidates.find { 
                it.name.contains("Service", ignoreCase = true) ||
                it.packageName?.contains("service") == true
            }?.let { return it }
        }
        
        if (context.contains("repository", ignoreCase = true)) {
            candidates.find { 
                it.name.contains("Repository", ignoreCase = true) ||
                it.packageName?.contains("repo") == true
            }?.let { return it }
        }
        
        // 3. Preferir classes do próprio projeto sobre externas
        candidates.find { !it.modifiers.contains("external") }?.let { return it }
        
        // 4. Se não conseguir decidir, retorna o primeiro
        return candidates.firstOrNull()
    }
}