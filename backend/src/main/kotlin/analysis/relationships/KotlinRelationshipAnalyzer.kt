package com.codemapper.analysis.relationships

import com.codemapper.analysis.model.ClassInfo
import com.codemapper.analysis.model.MethodInfo
import java.nio.file.Path
import java.util.regex.Pattern

class KotlinRelationshipAnalyzer {
    
    private val importResolver = ImportResolver()
    private val methodCallDetector = MethodCallDetector()
    private val dependencyInjectionDetector = DIDetector()
    
    fun analyzeRelationships(
        classes: List<ClassInfo>,
        projectPath: Path
    ): RelationshipGraph {
        
        // 1. Construir índice de todas as classes do projeto
        val classIndex = buildClassIndex(classes)
        
        // 2. Resolver imports para relacionamentos diretos
        val importRelationships = extractImportRelationships(classes, classIndex)
        
        // 3. Detectar herança explícita
        val inheritanceRelationships = extractInheritanceRelationships(classes, classIndex)
        
        // 4. Detectar composição/agregação através de campos
        val compositionRelationships = extractCompositionRelationships(classes, classIndex)
        
        // 5. Detectar chamadas de metodo (via análise de codigo)
        val methodCallRelationships = extractMethodCallRelationships(classes, classIndex, projectPath)
        
        // 6. Detectar padrões de Dependency Injection
        val dependencyRelationships = extractDependencyInjectionRelationships(classes, classIndex)
        
        // 7. Detectar relacionamentos genéricos
        val genericRelationships = extractGenericRelationships(classes, classIndex)
        
        val allRelationships = importRelationships + 
                              inheritanceRelationships + 
                              compositionRelationships + 
                              methodCallRelationships + 
                              dependencyRelationships + 
                              genericRelationships
        
        return RelationshipGraph(
            relationships = allRelationships,
            classes = classes.map { it.name },
            statistics = calculateStatistics(allRelationships, classes)
        )
    }
    
    private fun buildClassIndex(classes: List<ClassInfo>): Map<String, ClassInfo> {
        val index = mutableMapOf<String, ClassInfo>()
        
        classes.forEach { classInfo ->
            // Indexar por nome simples
            index[classInfo.name] = classInfo
            
            // Indexar por nome completo (se tiver package)
            classInfo.packageName?.let { pkg ->
                index["$pkg.${classInfo.name}"] = classInfo
            }
            
            // Indexar por imports (para resolver referências)
            classInfo.imports.forEach { import ->
                if (import.endsWith(".${classInfo.name}")) {
                    index[import] = classInfo
                }
            }
        }
        
        return index
    }
    
    private fun extractImportRelationships(
        classes: List<ClassInfo>,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        val relationships = mutableListOf<ClassRelationship>()
        
        classes.forEach { fromClass ->
            fromClass.imports.forEach { import ->
                // Tentar resolver o import
                val importedClassName = import.substringAfterLast(".")
                classIndex[import]?.let { toClass ->
                    relationships.add(
                        ClassRelationship(
                            fromClass = fromClass.name,
                            toClass = toClass.name,
                            relationshipType = RelationshipType.IMPORTS,
                            details = RelationshipDetails(
                                sourceLocation = SourceLocation(
                                    filePath = fromClass.filePath,
                                    startLine = 1, // Imports geralmente no topo
                                    endLine = 1,
                                    context = "import $import"
                                ),
                                confidence = 1.0f,
                                description = "Direct import statement",
                                additionalInfo = mapOf("import" to import)
                            )
                        )
                    )
                }
            }
        }
        
        return relationships
    }
    
    private fun extractInheritanceRelationships(
        classes: List<ClassInfo>,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        val relationships = mutableListOf<ClassRelationship>()
        
        classes.forEach { fromClass ->
            // Herança (extends)
            fromClass.superclass?.let { superclassName ->
                val resolvedSuperclass = resolveClassName(superclassName, fromClass, classIndex)
                resolvedSuperclass?.let { toClass ->
                    relationships.add(
                        ClassRelationship(
                            fromClass = fromClass.name,
                            toClass = toClass.name,
                            relationshipType = RelationshipType.EXTENDS,
                            details = RelationshipDetails(
                                sourceLocation = SourceLocation(
                                    filePath = fromClass.filePath,
                                    startLine = 1,
                                    endLine = 1,
                                    context = "class ${fromClass.name} : $superclassName"
                                ),
                                confidence = 1.0f,
                                description = "Class inheritance",
                                additionalInfo = mapOf("superclass" to superclassName)
                            )
                        )
                    )
                }
            }
            
            // Interfaces (implements)
            fromClass.interfaces.forEach { interfaceName ->
                val resolvedInterface = resolveClassName(interfaceName, fromClass, classIndex)
                resolvedInterface?.let { toClass ->
                    relationships.add(
                        ClassRelationship(
                            fromClass = fromClass.name,
                            toClass = toClass.name,
                            relationshipType = RelationshipType.IMPLEMENTS,
                            details = RelationshipDetails(
                                sourceLocation = SourceLocation(
                                    filePath = fromClass.filePath,
                                    startLine = 1,
                                    endLine = 1,
                                    context = "class ${fromClass.name} : $interfaceName"
                                ),
                                confidence = 1.0f,
                                description = "Interface implementation",
                                additionalInfo = mapOf("interface" to interfaceName)
                            )
                        )
                    )
                }
            }
        }
        
        return relationships
    }
    
    private fun extractCompositionRelationships(
        classes: List<ClassInfo>,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        val relationships = mutableListOf<ClassRelationship>()
        
        classes.forEach { fromClass ->
            // Análise de campos (properties)
            fromClass.fields.forEach { field ->
                field.type?.let { fieldTypeName ->
                    val cleanTypeName = cleanGenericType(fieldTypeName)
                    val resolvedType = resolveClassName(cleanTypeName, fromClass, classIndex)
                    
                    resolvedType?.let { toClass ->
                        val relationshipType = determineCompositionType(field, fromClass)
                        
                        relationships.add(
                            ClassRelationship(
                                fromClass = fromClass.name,
                                toClass = toClass.name,
                                relationshipType = relationshipType,
                                details = RelationshipDetails(
                                    sourceLocation = SourceLocation(
                                        filePath = fromClass.filePath,
                                        startLine = 1,
                                        endLine = 1,
                                        context = "val ${field.name}: ${field.type}"
                                    ),
                                    confidence = 0.9f,
                                    description = "Field type relationship",
                                    additionalInfo = mapOf(
                                        "fieldName" to field.name,
                                        "fieldType" to fieldTypeName,
                                        "modifiers" to field.modifiers.joinToString(",")
                                    )
                                )
                            )
                        )
                    }
                }
            }
            
            // Análise de parâmetros de métodos
            fromClass.methods.forEach { method ->
                method.parameters.forEach { param ->
                    param.type?.let { paramTypeName ->
                        val cleanTypeName = cleanGenericType(paramTypeName)
                        val resolvedType = resolveClassName(cleanTypeName, fromClass, classIndex)
                        
                        resolvedType?.let { toClass ->
                            relationships.add(
                                ClassRelationship(
                                    fromClass = fromClass.name,
                                    toClass = toClass.name,
                                    relationshipType = RelationshipType.ASSOCIATION,
                                    details = RelationshipDetails(
                                        sourceLocation = SourceLocation(
                                            filePath = fromClass.filePath,
                                            startLine = 1,
                                            endLine = 1,
                                            context = "fun ${method.name}(${param.name}: ${param.type})"
                                        ),
                                        confidence = 0.8f,
                                        description = "Method parameter relationship",
                                        additionalInfo = mapOf(
                                            "methodName" to method.name,
                                            "paramName" to param.name,
                                            "paramType" to paramTypeName
                                        )
                                    )
                                )
                            )
                        }
                    }
                }
                
                // Tipo de retorno
                method.returnType?.let { returnTypeName ->
                    val cleanTypeName = cleanGenericType(returnTypeName)
                    val resolvedType = resolveClassName(cleanTypeName, fromClass, classIndex)
                    
                    resolvedType?.let { toClass ->
                        relationships.add(
                            ClassRelationship(
                                fromClass = fromClass.name,
                                toClass = toClass.name,
                                relationshipType = RelationshipType.ASSOCIATION,
                                details = RelationshipDetails(
                                    sourceLocation = SourceLocation(
                                        filePath = fromClass.filePath,
                                        startLine = 1,
                                        endLine = 1,
                                        context = "fun ${method.name}(): $returnTypeName"
                                    ),
                                    confidence = 0.8f,
                                    description = "Method return type relationship",
                                    additionalInfo = mapOf(
                                        "methodName" to method.name,
                                        "returnType" to returnTypeName
                                    )
                                )
                            )
                        )
                    }
                }
            }
        }
        
        return relationships
    }
    
    private fun extractMethodCallRelationships(
        classes: List<ClassInfo>,
        classIndex: Map<String, ClassInfo>,
        projectPath: Path
    ): List<ClassRelationship> {
        // Esta é a parte "mágica" - análise de código para detectar chamadas
        return methodCallDetector.detectMethodCalls(classes, classIndex, projectPath)
    }
    
    private fun extractDependencyInjectionRelationships(
        classes: List<ClassInfo>,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        return dependencyInjectionDetector.detectDIPatterns(classes, classIndex)
    }
    
    private fun extractGenericRelationships(
        classes: List<ClassInfo>,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        val relationships = mutableListOf<ClassRelationship>()
        
        classes.forEach { fromClass ->
            // Analisar tipos genéricos em campos, métodos, etc.
            fromClass.fields.forEach { field ->
                field.type?.let { fieldType ->
                    extractGenericParameters(fieldType).forEach { genericParam ->
                        val resolvedType = resolveClassName(genericParam, fromClass, classIndex)
                        resolvedType?.let { toClass ->
                            relationships.add(
                                ClassRelationship(
                                    fromClass = fromClass.name,
                                    toClass = toClass.name,
                                    relationshipType = RelationshipType.GENERIC_PARAMETER,
                                    details = RelationshipDetails(
                                        sourceLocation = SourceLocation(
                                            filePath = fromClass.filePath,
                                            startLine = 1,
                                            endLine = 1,
                                            context = "val ${field.name}: $fieldType"
                                        ),
                                        confidence = 0.9f,
                                        description = "Generic parameter relationship",
                                        additionalInfo = mapOf(
                                            "genericType" to fieldType,
                                            "parameter" to genericParam
                                        )
                                    )
                                )
                            )
                        }
                    }
                }
            }
        }
        
        return relationships
    }
    
    // === UTILITÁRIOS DE RESOLUÇÃO ===
    
    private fun resolveClassName(
        className: String,
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): ClassInfo? {
        return importResolver.resolveClass(className, sourceClass, classIndex)
    }
    
    private fun cleanGenericType(typeName: String): String {
        // Remove generics: "List<User>" -> "List"
        return typeName.substringBefore("<").trim()
    }
    
    private fun extractGenericParameters(typeName: String): List<String> {
        // Extrai parâmetros genéricos: "List<User>" -> ["User"]
        val genericPattern = Pattern.compile("<(.+)>")
        val matcher = genericPattern.matcher(typeName)
        
        return if (matcher.find()) {
            matcher.group(1).split(",").map { it.trim() }
        } else {
            emptyList()
        }
    }
    
    private fun determineCompositionType(
        field: com.codemapper.analysis.model.FieldInfo,
        ownerClass: ClassInfo
    ): RelationshipType {
        return when {
            field.modifiers.contains("private") -> RelationshipType.COMPOSITION
            field.modifiers.contains("final") -> RelationshipType.COMPOSITION
            else -> RelationshipType.AGGREGATION
        }
    }
    
    private fun calculateStatistics(
        relationships: List<ClassRelationship>,
        classes: List<ClassInfo>
    ): RelationshipStatistics {
        val relationshipsByType = relationships.groupBy { it.relationshipType }
            .mapValues { it.value.size }
        
        val classConnections = relationships.flatMap { listOf(it.fromClass, it.toClass) }
            .groupBy { it }
            .mapValues { it.value.size }
            .toList()
            .sortedByDescending { it.second }
            .take(10)
        
        val packageCoupling = classes.groupBy { it.packageName ?: "default" }
            .mapValues { entry ->
                val packageClasses = entry.value.map { it.name }
                relationships.filter { it.fromClass in packageClasses }
                    .map { it.toClass }
                    .distinct()
                    .filter { it !in packageClasses } // Dependências externas
            }
        
        return RelationshipStatistics(
            totalRelationships = relationships.size,
            relationshipsByType = relationshipsByType,
            mostConnectedClasses = classConnections,
            packageCoupling = packageCoupling
        )
    }
}