package com.codemapper.analysis.relationships

import com.codemapper.analysis.model.ClassInfo

/**
 * Detecta padrões de Dependency Injection que ANTLR4 não consegue inferir
 * Usa heurísticas e pattern matching para identificar relacionamentos de DI
 */
class DIDetector {
    
    private val importResolver = ImportResolver()
    
    // Padrões conhecidos de DI
    private val diAnnotations = setOf(
        "Inject", "Autowired", "Component", "Service", "Repository", 
        "Controller", "RestController", "Configuration", "Bean"
    )
    
    private val diFrameworkPackages = setOf(
        "javax.inject", "org.springframework", "com.google.inject", 
        "dagger", "hilt", "koin"
    )
    
    fun detectDIPatterns(
        classes: List<ClassInfo>,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        classes.forEach { sourceClass ->
            // 1. Constructor Injection
            relationships.addAll(detectConstructorInjection(sourceClass, classIndex))
            
            // 2. Field Injection
            relationships.addAll(detectFieldInjection(sourceClass, classIndex))
            
            // 3. Service Locator Pattern
            relationships.addAll(detectServiceLocator(sourceClass, classIndex))
            
            // 4. Factory Patterns
            relationships.addAll(detectFactoryPatterns(sourceClass, classIndex))
            
            // 5. Interface -> Implementation mapping
            relationships.addAll(detectInterfaceImplementationBinding(sourceClass, classIndex))
        }
        
        return relationships
    }
    
    private fun detectConstructorInjection(
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        // Heurística: Se classe tem DI annotation + constructor com dependencies
        val hasDIAnnotation = sourceClass.modifiers.any { it in diAnnotations } ||
                             sourceClass.imports.any { import ->
                                 diFrameworkPackages.any { pkg -> import.startsWith(pkg) }
                             }
        
        if (hasDIAnnotation) {
            // Analisar campos private/val que provavelmente são injetados
            sourceClass.fields.forEach { field ->
                if (isLikelyInjectedField(field)) {
                    field.type?.let { typeName ->
                        val resolvedType = importResolver.resolveClass(typeName, sourceClass, classIndex)
                        
                        resolvedType?.let { targetClass ->
                            relationships.add(
                                ClassRelationship(
                                    fromClass = sourceClass.name,
                                    toClass = targetClass.name,
                                    relationshipType = RelationshipType.DEPENDENCY,
                                    details = RelationshipDetails(
                                        sourceLocation = SourceLocation(
                                            filePath = sourceClass.filePath,
                                            startLine = 1,
                                            endLine = 1,
                                            context = "private val ${field.name}: ${field.type}"
                                        ),
                                        confidence = 0.8f,
                                        description = "Constructor injection dependency",
                                        additionalInfo = mapOf(
                                            "injectionType" to "constructor",
                                            "fieldName" to field.name,
                                            "fieldType" to typeName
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
    
    private fun detectFieldInjection(
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        // Procurar campos que têm padrão de field injection
        sourceClass.fields.forEach { field ->
            
            // Heurística: campos lateinit var são frequentemente injetados
            val isLateinitVar = field.modifiers.contains("lateinit") || 
                               field.modifiers.contains("var")
            
            // Ou campos com tipos que terminam em Service, Repository, etc.
            val hasServiceLikeName = field.type?.let { typeName ->
                typeName.endsWith("Service") || 
                typeName.endsWith("Repository") || 
                typeName.endsWith("Manager") ||
                typeName.endsWith("Provider") ||
                typeName.endsWith("Factory")
            } ?: false
            
            if (isLateinitVar || hasServiceLikeName) {
                field.type?.let { typeName ->
                    val resolvedType = importResolver.resolveClass(typeName, sourceClass, classIndex)
                    
                    resolvedType?.let { targetClass ->
                        relationships.add(
                            ClassRelationship(
                                fromClass = sourceClass.name,
                                toClass = targetClass.name,
                                relationshipType = RelationshipType.DEPENDENCY,
                                details = RelationshipDetails(
                                    sourceLocation = SourceLocation(
                                        filePath = sourceClass.filePath,
                                        startLine = 1,
                                        endLine = 1,
                                        context = "lateinit var ${field.name}: ${field.type}"
                                    ),
                                    confidence = 0.7f,
                                    description = "Field injection dependency",
                                    additionalInfo = mapOf(
                                        "injectionType" to "field",
                                        "fieldName" to field.name,
                                        "fieldType" to typeName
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
    
    private fun detectServiceLocator(
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        // Procurar métodos que seguem padrão Service Locator
        sourceClass.methods.forEach { method ->
            
            // Heurísticas para Service Locator:
            // - métodos estáticos que retornam services
            // - métodos getXxxService()
            // - métodos getInstance()
            val isServiceLocator = method.modifiers.contains("static") && (
                method.name.startsWith("get") && method.name.endsWith("Service") ||
                method.name.startsWith("get") && method.name.endsWith("Repository") ||
                method.name == "getInstance" ||
                method.name.startsWith("create") && method.name.endsWith("Service")
            )
            
            if (isServiceLocator) {
                method.returnType?.let { returnTypeName ->
                    val resolvedType = importResolver.resolveClass(returnTypeName, sourceClass, classIndex)
                    
                    resolvedType?.let { targetClass ->
                        relationships.add(
                            ClassRelationship(
                                fromClass = sourceClass.name,
                                toClass = targetClass.name,
                                relationshipType = RelationshipType.DEPENDENCY,
                                details = RelationshipDetails(
                                    sourceLocation = SourceLocation(
                                        filePath = sourceClass.filePath,
                                        startLine = 1,
                                        endLine = 1,
                                        context = "fun ${method.name}(): ${method.returnType}"
                                    ),
                                    confidence = 0.6f,
                                    description = "Service Locator pattern",
                                    additionalInfo = mapOf(
                                        "locatorMethod" to method.name,
                                        "serviceType" to returnTypeName,
                                        "pattern" to "service_locator"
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
    
    private fun detectFactoryPatterns(
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        // Detectar Factory patterns
        val isFactory = sourceClass.name.endsWith("Factory") || 
                       sourceClass.name.endsWith("Builder") ||
                       sourceClass.name.endsWith("Provider")
        
        if (isFactory) {
            sourceClass.methods.forEach { method ->
                
                // Métodos de factory tipicamente retornam objetos
                if (method.name.startsWith("create") || 
                    method.name.startsWith("build") ||
                    method.name.startsWith("provide") ||
                    method.name == "get") {
                    
                    method.returnType?.let { returnTypeName ->
                        val resolvedType = importResolver.resolveClass(returnTypeName, sourceClass, classIndex)
                        
                        resolvedType?.let { targetClass ->
                            relationships.add(
                                ClassRelationship(
                                    fromClass = sourceClass.name,
                                    toClass = targetClass.name,
                                    relationshipType = RelationshipType.DEPENDENCY,
                                    details = RelationshipDetails(
                                        sourceLocation = SourceLocation(
                                            filePath = sourceClass.filePath,
                                            startLine = 1,
                                            endLine = 1,
                                            context = "fun ${method.name}(): ${method.returnType}"
                                        ),
                                        confidence = 0.75f,
                                        description = "Factory pattern dependency",
                                        additionalInfo = mapOf(
                                            "factoryMethod" to method.name,
                                            "productType" to returnTypeName,
                                            "pattern" to "factory"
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
    
    private fun detectInterfaceImplementationBinding(
        sourceClass: ClassInfo,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        // Para cada interface implementada, criar relacionamento de binding
        sourceClass.interfaces.forEach { interfaceName ->
            val resolvedInterface = importResolver.resolveClass(interfaceName, sourceClass, classIndex)
            
            resolvedInterface?.let { interfaceClass ->
                
                // Se a interface tem annotation de DI, provavelmente é injetada
                val hasDIAnnotation = interfaceClass.imports.any { import ->
                    diFrameworkPackages.any { pkg -> import.startsWith(pkg) }
                }
                
                if (hasDIAnnotation) {
                    relationships.add(
                        ClassRelationship(
                            fromClass = interfaceClass.name,
                            toClass = sourceClass.name,
                            relationshipType = RelationshipType.DEPENDENCY,
                            details = RelationshipDetails(
                                sourceLocation = SourceLocation(
                                    filePath = sourceClass.filePath,
                                    startLine = 1,
                                    endLine = 1,
                                    context = "class ${sourceClass.name} : $interfaceName"
                                ),
                                confidence = 0.7f,
                                description = "Interface implementation binding",
                                additionalInfo = mapOf(
                                    "interface" to interfaceName,
                                    "implementation" to sourceClass.name,
                                    "pattern" to "interface_binding"
                                )
                            )
                        )
                    )
                }
            }
        }
        
        return relationships
    }
    
    // === UTILITÁRIOS ===
    
    private fun isLikelyInjectedField(field: com.codemapper.analysis.model.FieldInfo): Boolean {
        // Heurísticas para identificar campos injetados:
        
        // 1. Campos private val (constructor injection em Kotlin)
        val isPrivateVal = field.modifiers.contains("private") && 
                          field.modifiers.contains("final")
        
        // 2. Campos que terminam com Service, Repository, etc.
        val hasServiceLikeName = field.name.endsWith("Service") ||
                                field.name.endsWith("Repository") ||
                                field.name.endsWith("Manager") ||
                                field.name.endsWith("Provider")
        
        // 3. Tipo do campo sugere dependency
        val hasServiceLikeType = field.type?.let { typeName ->
            typeName.endsWith("Service") ||
            typeName.endsWith("Repository") ||
            typeName.endsWith("Manager") ||
            typeName.endsWith("Provider") ||
            typeName.endsWith("Factory")
        } ?: false
        
        return isPrivateVal && (hasServiceLikeName || hasServiceLikeType)
    }
}