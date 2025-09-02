package com.codemapper.analysis.visitors

import Java9Parser
import Java9ParserBaseVisitor
import com.codemapper.analysis.model.*

class JavaClassVisitor (private val filePath: String) : Java9ParserBaseVisitor<Unit>(){
    // ↑ BaseVisitor com () - herdando a classe e nao a interface

    // Estados do visitor
    private val classes = mutableListOf<ClassInfo>()
    private var currentPackage: String? = null
    private val globalImports = mutableListOf<String>()

    // Classe sendo processada
    private var currentClass: ClassInfoBuilder? = null
    
    // Modifiers temporários
    private var currentModifiers: List<String> = emptyList()

    // Resultado público
    fun getClasses(): List<ClassInfo> = classes.toList()

    override fun visitPackageDeclaration(ctx: Java9Parser.PackageDeclarationContext) : Unit {
        // ctx.qualifiedName().text = "com.example.project"
        currentPackage = ctx.qualifiedName().text
        return super.visitPackageDeclaration(ctx)
    }

    override fun visitImportDeclaration(ctx: Java9Parser.ImportDeclarationContext) : Unit {
        // ctx.qualifiedName().text = "java.util.List"
        val importName = ctx.qualifiedName().text
        globalImports.add(importName)
        return super.visitImportDeclaration(ctx)
    }

    override fun visitTypeDeclaration(ctx: Java9Parser.TypeDeclarationContext) {
        // Capturar modifiers no nível correto (typeDeclaration tem classOrInterfaceModifier*)
        val modifiers = ctx.classOrInterfaceModifier()?.map { modifier ->
            when {
                modifier.PUBLIC() != null -> "public"
                modifier.PRIVATE() != null -> "private"
                modifier.PROTECTED() != null -> "protected"
                modifier.STATIC() != null -> "static"
                modifier.FINAL() != null -> "final"
                modifier.ABSTRACT() != null -> "abstract"
                else -> modifier.text.lowercase()
            }
        } ?: emptyList()
        
        // Armazenar modifiers temporariamente
        currentModifiers = modifiers
        super.visitTypeDeclaration(ctx)
        currentModifiers = emptyList()
    }

    override fun visitClassDeclaration(ctx: Java9Parser.ClassDeclarationContext) {
        val className = ctx.Identifier().text
        val modifiers = currentModifiers
        
        // Capturar herança
        val superclass = ctx.typeType()?.text
        val interfaces = ctx.typeList()?.typeType()?.map { it.text } ?: emptyList()
        
        currentClass = ClassInfoBuilder(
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

    override fun visitEnumDeclaration(ctx: Java9Parser.EnumDeclarationContext) {
        val enumName = ctx.Identifier().text
        val modifiers = currentModifiers + "enum"
        
        // Interfaces implementadas pelo enum
        val interfaces = ctx.typeList()?.typeType()?.map { it.text } ?: emptyList()
        
        currentClass = ClassInfoBuilder(
            name = enumName,
            packageName = currentPackage,
            filePath = filePath,
            imports = globalImports.toList(),
            modifiers = modifiers,
            superclass = "java.lang.Enum", // Enums sempre estendem Enum
            interfaces = interfaces
        )
        
        // Adicionar constantes do enum como campos
        ctx.enumConstants()?.enumConstant()?.forEach { enumConst ->
            val constName = enumConst.Identifier().text
            val enumField = FieldInfo(
                name = constName,
                type = enumName,
                modifiers = listOf("public", "static", "final")
            )
            currentClass?.addField(enumField)
        }
        
        super.visitEnumDeclaration(ctx)

        currentClass?.let { classes.add(it.build()) }
        currentClass = null
    }

    override fun visitInterfaceDeclaration(ctx: Java9Parser.InterfaceDeclarationContext) {
        val interfaceName = ctx.Identifier().text
        val modifiers = currentModifiers + "interface"
        
        // Interfaces que esta interface estende
        val extendedInterfaces = ctx.typeList()?.typeType()?.map { it.text } ?: emptyList()
        
        currentClass = ClassInfoBuilder(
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

    override fun visitInterfaceMethodDeclaration(ctx: Java9Parser.InterfaceMethodDeclarationContext) {
        val methodName = ctx.interfaceCommonBodyDeclaration()?.Identifier()?.text ?: "unknown"
        val returnType = "Object" // Simplificado
        
        // Simplificar modifiers de interface
        val interfaceModifiers = listOf("public", "abstract")
        
        val methodInfo = MethodInfo(
            name = methodName,
            returnType = returnType,
            parameters = emptyList(), // Simplificado
            modifiers = interfaceModifiers
        )
        
        currentClass?.addMethod(methodInfo)
        super.visitInterfaceMethodDeclaration(ctx)
    }

    override fun visitMemberDeclaration(ctx: Java9Parser.MemberDeclarationContext) {
        // Simplificar modifiers por enquanto
        currentModifiers = emptyList()
        super.visitMemberDeclaration(ctx)
        currentModifiers = emptyList()
    }

    override fun visitMethodDeclaration(ctx: Java9Parser.MethodDeclarationContext) {
        val methodName = ctx.methodHeader().Identifier().text
        val returnType = ctx.methodHeader().typeTypeOrVoid().text.takeIf { it != "void" }
        val modifiers = currentModifiers
        
        // Parâmetros
        val parameters = ctx.methodHeader().formalParameters()
            ?.formalParameterList()?.formalParameter()?.map { param ->
                ParameterInfo(
                    name = param.variableDeclaratorId().Identifier().text,
                    type = param.typeType().text
                )
            } ?: emptyList()
        
        val methodInfo = MethodInfo(
            name = methodName,
            returnType = returnType,
            parameters = parameters,
            modifiers = modifiers
        )
        
        currentClass?.addMethod(methodInfo)
        super.visitMethodDeclaration(ctx)
    }

    override fun visitFieldDeclaration(ctx: Java9Parser.FieldDeclarationContext) {
        val fieldType = ctx.typeType().text
        val modifiers = currentModifiers
        
        // Múltiplos campos: "int x, y, z;"
        ctx.variableDeclarators().variableDeclarator().forEach { varDecl ->
            val fieldName = varDecl.variableDeclaratorId().Identifier().text
            val fieldInfo = FieldInfo(
                name = fieldName,
                type = fieldType,
                modifiers = modifiers
            )
            currentClass?.addField(fieldInfo)
        }
        
        super.visitFieldDeclaration(ctx)
    }

    // Utilitário para extrair modifiers
    private fun extractModifiers(modifierContexts: List<*>): List<String> {
        return modifierContexts.map { it.toString().lowercase() }
    }
}

// Classe auxiliar para construir ClassInfo
private class ClassInfoBuilder(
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