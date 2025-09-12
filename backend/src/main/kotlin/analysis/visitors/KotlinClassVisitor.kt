package com.codemapper.analysis.visitors

import KotlinParser
import KotlinParserBaseVisitor
import com.codemapper.analysis.model.*

class KotlinClassVisitor(private val filePath: String) : KotlinParserBaseVisitor<Unit>() {
    
    // Estados do visitor
    private val classes = mutableListOf<ClassInfo>()
    private var currentPackage: String? = null
    private val globalImports = mutableListOf<String>()
    
    // Classe sendo processada
    private var currentClass: KotlinClassInfoBuilder? = null
    
    // Modifiers temporários
    private var currentModifiers: List<String> = emptyList()
    
    // Resultado público
    fun getClasses(): List<ClassInfo> = classes.toList()
    
    // === PACKAGE & IMPORTS ===
    override fun visitPackageHeader(ctx: KotlinParser.PackageHeaderContext) {
        currentPackage = ctx.identifier().text
        super.visitPackageHeader(ctx)
    }
    
    override fun visitImportHeader(ctx: KotlinParser.ImportHeaderContext) {
        globalImports.add(ctx.identifier().text)
        super.visitImportHeader(ctx)
    }
    
    // === MODIFIERS ===
    override fun visitDeclaration(ctx: KotlinParser.DeclarationContext) {
        // Capturar modifiers antes de processar declaração
        ctx.classDeclaration()?.modifiers()?.modifier()?.let { modifiers ->
            currentModifiers = modifiers.map { modifier ->
                when {
                    modifier.PUBLIC() != null -> "public"
                    modifier.PRIVATE() != null -> "private"
                    modifier.PROTECTED() != null -> "protected"
                    modifier.INTERNAL() != null -> "internal"
                    modifier.OPEN() != null -> "open"
                    modifier.FINAL() != null -> "final"
                    modifier.ABSTRACT() != null -> "abstract"
                    modifier.OVERRIDE() != null -> "override"
                    modifier.DATA() != null -> "data"
                    modifier.SEALED() != null -> "sealed"
                    modifier.COMPANION() != null -> "companion"
                    else -> modifier.text
                }
            }
        }
        
        ctx.interfaceDeclaration()?.modifiers()?.modifier()?.let { modifiers ->
            currentModifiers = modifiers.map { it.text } + "interface"
        }
        
        ctx.enumDeclaration()?.modifiers()?.modifier()?.let { modifiers ->
            currentModifiers = modifiers.map { it.text } + "enum"
        }
        
        ctx.objectDeclaration()?.modifiers()?.modifier()?.let { modifiers ->
            currentModifiers = modifiers.map { it.text } + "object"
        }
        
        super.visitDeclaration(ctx)
        currentModifiers = emptyList()
    }
    
    // === CLASSES ===
    override fun visitClassDeclaration(ctx: KotlinParser.ClassDeclarationContext) {
        val className = ctx.Identifier().text
        val modifiers = currentModifiers.toMutableList()
        
        // Verificar se é sealed class
        if (modifiers.contains("sealed")) {
            modifiers.add("abstract") // Sealed classes são implicitamente abstract
        }
        
        // Capturar herança e interfaces
        val superTypes = ctx.superTypes()?.superType()?.map { it.type().text } ?: emptyList()
        val superclass = superTypes.firstOrNull()
        val interfaces = if (superTypes.size > 1) superTypes.drop(1) else emptyList()
        
        currentClass = KotlinClassInfoBuilder(
            name = className,
            packageName = currentPackage,
            filePath = filePath,
            imports = globalImports.toList(),
            modifiers = modifiers,
            superclass = superclass,
            interfaces = interfaces
        )
        
        super.visitClassDeclaration(ctx)
        
        currentClass?.let { classes.add(it.build()) }
        currentClass = null
    }
    
    // === INTERFACES ===
    override fun visitInterfaceDeclaration(ctx: KotlinParser.InterfaceDeclarationContext) {
        val interfaceName = ctx.Identifier().text
        val modifiers = currentModifiers
        
        // Interfaces que esta interface estende
        val extendedInterfaces = ctx.superTypes()?.superType()?.map { it.type().text } ?: emptyList()
        
        currentClass = KotlinClassInfoBuilder(
            name = interfaceName,
            packageName = currentPackage,
            filePath = filePath,
            imports = globalImports.toList(),
            modifiers = modifiers,
            superclass = null,
            interfaces = extendedInterfaces
        )
        
        super.visitInterfaceDeclaration(ctx)
        
        currentClass?.let { classes.add(it.build()) }
        currentClass = null
    }
    
    // === ENUMS ===
    override fun visitEnumDeclaration(ctx: KotlinParser.EnumDeclarationContext) {
        val enumName = ctx.Identifier().text
        val modifiers = currentModifiers
        
        // Interfaces implementadas pelo enum
        val interfaces = ctx.superTypes()?.superType()?.map { it.type().text } ?: emptyList()
        
        currentClass = KotlinClassInfoBuilder(
            name = enumName,
            packageName = currentPackage,
            filePath = filePath,
            imports = globalImports.toList(),
            modifiers = modifiers,
            superclass = "kotlin.Enum", // Enums em Kotlin estendem kotlin.Enum
            interfaces = interfaces
        )
        
        // Adicionar entradas do enum como campos
        ctx.enumClassBody()?.enumEntries()?.enumEntry()?.forEach { enumEntry ->
            val entryName = enumEntry.Identifier().text
            val enumField = FieldInfo(
                name = entryName,
                type = enumName,
                modifiers = listOf("public", "static", "final")
            )
            currentClass?.addField(enumField)
        }
        
        super.visitEnumDeclaration(ctx)
        
        currentClass?.let { classes.add(it.build()) }
        currentClass = null
    }
    
    // === OBJECTS ===
    override fun visitObjectDeclaration(ctx: KotlinParser.ObjectDeclarationContext) {
        val objectName = ctx.Identifier().text
        val modifiers = currentModifiers
        
        // Interfaces/classes que este object implementa/estende
        val superTypes = ctx.superTypes()?.superType()?.map { it.type().text } ?: emptyList()
        val superclass = superTypes.firstOrNull()
        val interfaces = if (superTypes.size > 1) superTypes.drop(1) else emptyList()
        
        currentClass = KotlinClassInfoBuilder(
            name = objectName,
            packageName = currentPackage,
            filePath = filePath,
            imports = globalImports.toList(),
            modifiers = modifiers,
            superclass = superclass,
            interfaces = interfaces
        )
        
        super.visitObjectDeclaration(ctx)
        
        currentClass?.let { classes.add(it.build()) }
        currentClass = null
    }
    
    // === FUNCTIONS ===
    override fun visitFunctionDeclaration(ctx: KotlinParser.FunctionDeclarationContext) {
        val functionName = ctx.Identifier().text
        val returnType = ctx.type()?.text // Kotlin pode ter type inference
        val modifiers = extractFunctionModifiers(ctx).toMutableList()
        
        // Verificar se é extension function
        val isExtension = ctx.receiverType() != null
        if (isExtension) {
            modifiers.add("extension")
            val receiverType = ctx.receiverType()?.text
            modifiers.add("receiver:$receiverType")
        }
        
        // Parâmetros
        val parameters = ctx.valueParameters().valueParameter()?.map { param ->
            ParameterInfo(
                name = param.Identifier().text,
                type = param.type().text
            )
        } ?: emptyList()
        
        val methodInfo = MethodInfo(
            name = functionName,
            returnType = returnType,
            parameters = parameters,
            modifiers = modifiers
        )
        
        // Se for extension function e não tiver classe atual, criar uma virtual
        if (isExtension && currentClass == null) {
            val receiverType = ctx.receiverType()?.text ?: "Unknown"
            val extensionClass = KotlinClassInfoBuilder(
                name = "${receiverType}Extensions",
                packageName = currentPackage,
                filePath = filePath,
                imports = globalImports.toList(),
                modifiers = listOf("extension")
            )
            extensionClass.addMethod(methodInfo)
            classes.add(extensionClass.build())
        } else {
            currentClass?.addMethod(methodInfo)
        }
        
        super.visitFunctionDeclaration(ctx)
    }
    
    // === PROPERTIES ===
    override fun visitPropertyDeclaration(ctx: KotlinParser.PropertyDeclarationContext) {
        val propertyName = ctx.variableDeclaration().Identifier().text
        val propertyType = ctx.type()?.text // Kotlin pode ter type inference
        val modifiers = extractPropertyModifiers(ctx)
        
        // Determinar se é val (imutable) ou var (mutable)
        val isVal = ctx.VAL() != null
        val finalModifiers = if (isVal) modifiers + "final" else modifiers
        
        val fieldInfo = FieldInfo(
            name = propertyName,
            type = propertyType,
            modifiers = finalModifiers
        )
        
        currentClass?.addField(fieldInfo)
        super.visitPropertyDeclaration(ctx)
    }
    
    // === COMPANION OBJECTS ===
    override fun visitCompanionObject(ctx: KotlinParser.CompanionObjectContext) {
        val companionName = ctx.Identifier()?.text ?: "Companion"
        val modifiers = listOf("companion", "object")
        
        // Criar companion como classe separada
        val companionClass = KotlinClassInfoBuilder(
            name = companionName,
            packageName = currentPackage,
            filePath = filePath,
            imports = globalImports.toList(),
            modifiers = modifiers
        )
        
        // Temporariamente trocar currentClass para capturar métodos do companion
        val parentClass = currentClass
        currentClass = companionClass
        
        super.visitCompanionObject(ctx)
        
        // Adicionar companion como classe separada
        classes.add(companionClass.build())
        
        // Restaurar classe pai
        currentClass = parentClass
    }
    
    // === UTILITÁRIOS ===
    private fun extractFunctionModifiers(ctx: KotlinParser.FunctionDeclarationContext): List<String> {
        return ctx.modifiers()?.modifier()?.map { modifier ->
            when {
                modifier.PUBLIC() != null -> "public"
                modifier.PRIVATE() != null -> "private"
                modifier.PROTECTED() != null -> "protected"
                modifier.INTERNAL() != null -> "internal"
                modifier.OPEN() != null -> "open"
                modifier.FINAL() != null -> "final"
                modifier.ABSTRACT() != null -> "abstract"
                modifier.OVERRIDE() != null -> "override"
                else -> modifier.text
            }
        } ?: emptyList()
    }
    
    private fun extractPropertyModifiers(ctx: KotlinParser.PropertyDeclarationContext): List<String> {
        return ctx.modifiers()?.modifier()?.map { modifier ->
            when {
                modifier.PUBLIC() != null -> "public"
                modifier.PRIVATE() != null -> "private"
                modifier.PROTECTED() != null -> "protected"
                modifier.INTERNAL() != null -> "internal"
                modifier.OPEN() != null -> "open"
                modifier.FINAL() != null -> "final"
                modifier.ABSTRACT() != null -> "abstract"
                modifier.OVERRIDE() != null -> "override"
                else -> modifier.text
            }
        } ?: listOf("public") // Kotlin properties são public por padrão
    }
}

// Usar ClassInfoBuilder compartilhada
private class KotlinClassInfoBuilder(
    private val name: String,
    private val packageName: String?,
    private val filePath: String,
    private val imports: List<String>,
    private val modifiers: List<String>,
    private val superclass: String? = null,
    private val interfaces: List<String> = emptyList()
) {
    private val methods = mutableListOf<MethodInfo>()
    private val fields = mutableListOf<FieldInfo>()
    
    fun addMethod(method: MethodInfo) {
        methods.add(method)
    }
    
    fun addField(field: FieldInfo) {
        fields.add(field)
    }
    
    fun build(): ClassInfo {
        return ClassInfo(
            name = name,
            packageName = packageName,
            filePath = filePath,
            methods = methods.toList(),
            fields = fields.toList(),
            imports = imports,
            modifiers = modifiers,
            superclass = superclass,
            interfaces = interfaces
        )
    }
}