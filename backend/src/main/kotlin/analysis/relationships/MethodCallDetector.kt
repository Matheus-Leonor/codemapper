package com.codemapper.analysis.relationships

import com.codemapper.analysis.model.ClassInfo
import java.nio.file.Files
import java.nio.file.Path
import java.util.regex.Pattern

/**
 * Detecta chamadas de método analisando o código fonte
 * Contorna a limitação do ANTLR4 que só vê estrutura, não semântica
 */
class MethodCallDetector {
    
    private val importResolver = ImportResolver()
    
    // Padrões regex para detectar diferentes tipos de chamadas
    private val methodCallPatterns = mapOf(
        "instance_call" to Pattern.compile("""(\w+)\.(\w+)\s*\("""), // obj.method()
        "static_call" to Pattern.compile("""(\w+)::(\w+)\s*\("""),   // Class::method()  
        "constructor" to Pattern.compile("""=\s*(\w+)\s*\("""),      // = Type()
        "chained_call" to Pattern.compile("""\.(\w+)\s*\([^)]*\)\.(\w+)"""), // obj.method().method()
        "extension_call" to Pattern.compile("""(\w+)\.(\w+)\s*\{""")  // obj.method { }
    )
    
    fun detectMethodCalls(
        classes: List<ClassInfo>,
        classIndex: Map<String, ClassInfo>,
        projectPath: Path
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        classes.forEach { sourceClass ->
            val sourceCode = readSourceCode(sourceClass.filePath, projectPath)
            if (sourceCode != null) {
                
                // Detectar diferentes tipos de chamadas
                relationships.addAll(detectInstanceCalls(sourceClass, sourceCode, classIndex))
                relationships.addAll(detectStaticCalls(sourceClass, sourceCode, classIndex))
                relationships.addAll(detectConstructorCalls(sourceClass, sourceCode, classIndex))
                relationships.addAll(detectChainedCalls(sourceClass, sourceCode, classIndex))
                relationships.addAll(detectExtensionCalls(sourceClass, sourceCode, classIndex))
            }
        }
        
        return relationships.distinctBy { "${it.fromClass}-${it.toClass}-${it.relationshipType}" }
    }
    
    private fun detectInstanceCalls(
        sourceClass: ClassInfo,
        sourceCode: String,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        val pattern = methodCallPatterns["instance_call"]!!
        val matcher = pattern.matcher(sourceCode)
        
        while (matcher.find()) {
            val objectName = matcher.group(1)
            val methodName = matcher.group(2)
            
            // Tentar resolver que tipo é o objeto
            val objectType = resolveObjectType(objectName, sourceClass, sourceCode, classIndex)
            
            objectType?.let { targetClass ->
                // Verificar se a classe alvo realmente tem esse método
                if (targetClass.methods.any { it.name == methodName }) {
                    relationships.add(
                        ClassRelationship(
                            fromClass = sourceClass.name,
                            toClass = targetClass.name,
                            relationshipType = RelationshipType.METHOD_CALL,
                            details = RelationshipDetails(
                                sourceLocation = SourceLocation(
                                    filePath = sourceClass.filePath,
                                    startLine = getLineNumber(sourceCode, matcher.start()),
                                    endLine = getLineNumber(sourceCode, matcher.end()),
                                    context = matcher.group()
                                ),
                                confidence = 0.8f,
                                description = "Instance method call: $objectName.$methodName()",
                                additionalInfo = mapOf(
                                    "objectName" to objectName,
                                    "methodName" to methodName,
                                    "callType" to "instance"
                                )
                            )
                        )
                    )
                }
            }
        }
        
        return relationships
    }
    
    private fun detectStaticCalls(
        sourceClass: ClassInfo,
        sourceCode: String,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        val pattern = methodCallPatterns["static_call"]!!
        val matcher = pattern.matcher(sourceCode)
        
        while (matcher.find()) {
            val className = matcher.group(1)
            val methodName = matcher.group(2)
            
            // Resolver classe pelo nome
            val targetClass = importResolver.resolveClass(className, sourceClass, classIndex)
            
            targetClass?.let { 
                relationships.add(
                    ClassRelationship(
                        fromClass = sourceClass.name,
                        toClass = targetClass.name,
                        relationshipType = RelationshipType.STATIC_CALL,
                        details = RelationshipDetails(
                            sourceLocation = SourceLocation(
                                filePath = sourceClass.filePath,
                                startLine = getLineNumber(sourceCode, matcher.start()),
                                endLine = getLineNumber(sourceCode, matcher.end()),
                                context = matcher.group()
                            ),
                            confidence = 0.9f,
                            description = "Static method call: $className::$methodName()",
                            additionalInfo = mapOf(
                                "className" to className,
                                "methodName" to methodName,
                                "callType" to "static"
                            )
                        )
                    )
                )
            }
        }
        
        return relationships
    }
    
    private fun detectConstructorCalls(
        sourceClass: ClassInfo,
        sourceCode: String,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        val pattern = methodCallPatterns["constructor"]!!
        val matcher = pattern.matcher(sourceCode)
        
        while (matcher.find()) {
            val className = matcher.group(1)
            
            // Resolver classe pelo nome
            val targetClass = importResolver.resolveClass(className, sourceClass, classIndex)
            
            targetClass?.let {
                relationships.add(
                    ClassRelationship(
                        fromClass = sourceClass.name,
                        toClass = targetClass.name,
                        relationshipType = RelationshipType.CONSTRUCTOR_CALL,
                        details = RelationshipDetails(
                            sourceLocation = SourceLocation(
                                filePath = sourceClass.filePath,
                                startLine = getLineNumber(sourceCode, matcher.start()),
                                endLine = getLineNumber(sourceCode, matcher.end()),
                                context = matcher.group()
                            ),
                            confidence = 0.95f,
                            description = "Constructor call: $className()",
                            additionalInfo = mapOf(
                                "className" to className,
                                "callType" to "constructor"
                            )
                        )
                    )
                )
            }
        }
        
        return relationships
    }
    
    private fun detectChainedCalls(
        sourceClass: ClassInfo,
        sourceCode: String,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        // Detectar padrões como: obj.method1().method2().method3()
        val chainPattern = Pattern.compile("""(\w+(?:\.\w+\([^)]*\))+)""")
        val matcher = chainPattern.matcher(sourceCode)
        
        while (matcher.find()) {
            val fullChain = matcher.group(1)
            
            // Analisar cada parte da cadeia
            val parts = fullChain.split(".")
            if (parts.size >= 2) {
                val initialObject = parts[0]
                
                // Tentar resolver o tipo do objeto inicial
                val initialType = resolveObjectType(initialObject, sourceClass, sourceCode, classIndex)
                
                initialType?.let { targetClass ->
                    relationships.add(
                        ClassRelationship(
                            fromClass = sourceClass.name,
                            toClass = targetClass.name,
                            relationshipType = RelationshipType.METHOD_CALL,
                            details = RelationshipDetails(
                                sourceLocation = SourceLocation(
                                    filePath = sourceClass.filePath,
                                    startLine = getLineNumber(sourceCode, matcher.start()),
                                    endLine = getLineNumber(sourceCode, matcher.end()),
                                    context = fullChain
                                ),
                                confidence = 0.7f,
                                description = "Chained method call: $fullChain",
                                additionalInfo = mapOf(
                                    "chainedCall" to fullChain,
                                    "callType" to "chained"
                                )
                            )
                        )
                    )
                }
            }
        }
        
        return relationships
    }
    
    private fun detectExtensionCalls(
        sourceClass: ClassInfo,
        sourceCode: String,
        classIndex: Map<String, ClassInfo>
    ): List<ClassRelationship> {
        
        val relationships = mutableListOf<ClassRelationship>()
        
        // Detectar extension functions: obj.extensionMethod { ... }
        val pattern = methodCallPatterns["extension_call"]!!
        val matcher = pattern.matcher(sourceCode)
        
        while (matcher.find()) {
            val objectName = matcher.group(1)
            val methodName = matcher.group(2)
            
            // Buscar extension functions no projeto
            val extensionClass = findExtensionFunction(methodName, classIndex)
            
            extensionClass?.let { targetClass ->
                relationships.add(
                    ClassRelationship(
                        fromClass = sourceClass.name,
                        toClass = targetClass.name,
                        relationshipType = RelationshipType.METHOD_CALL,
                        details = RelationshipDetails(
                            sourceLocation = SourceLocation(
                                filePath = sourceClass.filePath,
                                startLine = getLineNumber(sourceCode, matcher.start()),
                                endLine = getLineNumber(sourceCode, matcher.end()),
                                context = matcher.group()
                            ),
                            confidence = 0.6f,
                            description = "Extension method call: $objectName.$methodName { }",
                            additionalInfo = mapOf(
                                "objectName" to objectName,
                                "methodName" to methodName,
                                "callType" to "extension"
                            )
                        )
                    )
                )
            }
        }
        
        return relationships
    }
    
    // === UTILITÁRIOS ===
    
    private fun resolveObjectType(
        objectName: String,
        sourceClass: ClassInfo,
        sourceCode: String,
        classIndex: Map<String, ClassInfo>
    ): ClassInfo? {
        
        // Estratégias para resolver o tipo de um objeto:
        
        // 1. Procurar declaração de variável no código
        val variableDeclarationPattern = Pattern.compile(
            """(?:val|var)\s+$objectName\s*:\s*(\w+)""", 
            Pattern.MULTILINE
        )
        val matcher = variableDeclarationPattern.matcher(sourceCode)
        
        if (matcher.find()) {
            val typeName = matcher.group(1)
            return importResolver.resolveClass(typeName, sourceClass, classIndex)
        }
        
        // 2. Procurar nos campos da classe
        sourceClass.fields.find { it.name == objectName }?.let { field ->
            field.type?.let { typeName ->
                return importResolver.resolveClass(typeName, sourceClass, classIndex)
            }
        }
        
        // 3. Procurar nos parâmetros dos métodos
        sourceClass.methods.forEach { method ->
            method.parameters.find { it.name == objectName }?.let { param ->
                param.type?.let { typeName ->
                    return importResolver.resolveClass(typeName, sourceClass, classIndex)
                }
            }
        }
        
        // 4. Procurar por inicialização (= ClassName())
        val initializationPattern = Pattern.compile(
            """$objectName\s*=\s*(\w+)\s*\(""",
            Pattern.MULTILINE
        )
        val initMatcher = initializationPattern.matcher(sourceCode)
        
        if (initMatcher.find()) {
            val typeName = initMatcher.group(1)
            return importResolver.resolveClass(typeName, sourceClass, classIndex)
        }
        
        return null
    }
    
    private fun findExtensionFunction(
        methodName: String,
        classIndex: Map<String, ClassInfo>
    ): ClassInfo? {
        
        // Procurar classes que têm métodos extension
        return classIndex.values.find { classInfo ->
            classInfo.methods.any { method ->
                method.name == methodName && 
                method.modifiers.contains("extension")
            }
        }
    }
    
    private fun readSourceCode(filePath: String, projectPath: Path): String? {
        return try {
            val absolutePath = if (filePath.startsWith("/") || filePath.contains(":")) {
                Path.of(filePath)
            } else {
                projectPath.resolve(filePath)
            }
            
            if (Files.exists(absolutePath)) {
                Files.readString(absolutePath)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
    
    private fun getLineNumber(sourceCode: String, position: Int): Int {
        return sourceCode.substring(0, position).count { it == '\n' } + 1
    }
}