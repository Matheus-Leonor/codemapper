package com.codemapper.analysis.visitors

import Java9Parser
import Java9ParserBaseVisitor
import com.codemapper.analysis.model.*

class JavaClassVisitor (private val filePath: String) : Java9ParserBaseVisitor<Unit>(){
    // ↑ BaseVisitor com () - herdando a classe e nao a interface

    // Estados do visitor
    private val classes = mutableListOf <ClassInfo>()
    private var currentPackage: String? = null
    private val globalImports = mutableListOf<String>()

    // Classe  sendo processadaz
    private var currentClass: ClassInfoBuilder? = null

    // Resultado público
    fun getClasses(): List<ClassInfo> = classes.toList()

    override fun visitImportDeclaration(ctx: Java9Parser.ImportDeclarationContext) : Unit {
        // ctx.qualifiedName().text = "java.util.List"
        val importName = ctx.qualifiedName().text
        globalImports.add(importName)
        return super.visitImportDeclaration(ctx)
    }

    override fun visitPackageDeclaration(ctx: Java9Parser.PackageDeclarationContext) : Unit {
        // ctx.qualifiedName().text = "com.example.project"
        currentPackage = ctx.qualifiedName().text
        return super.visitPackageDeclaration(ctx)
    }

    override fun visitClassDeclaration(ctx: Java9Parser.ClassDeclarationContext) : Unit {
        return super.visitClassDeclaration(ctx)
    }

}