package com.codemapper.analysis.visitors

import Java9Lexer
import Java9Parser
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import java.io.File

class JavaClassVisitorTest {
    
    @Test
    fun `should parse Java class correctly`() {
        // Arquivo de teste
        val testFile = File("TestClass.java")
        val javaCode = testFile.readText()
        
        // Parse ANTLR
        val lexer = Java9Lexer(CharStreams.fromString(javaCode))
        val tokens = CommonTokenStream(lexer)
        val parser = Java9Parser(tokens)
        val tree = parser.compilationUnit()
        
        // Visitor
        val visitor = JavaClassVisitor(testFile.absolutePath)
        visitor.visit(tree)
        val classes = visitor.getClasses()
        
        // Validações
        assertEquals(1, classes.size)
        
        val testClass = classes[0]
        assertEquals("TestClass", testClass.name)
        assertEquals("com.example.test", testClass.packageName)
        assertEquals(2, testClass.imports.size)
        assertTrue(testClass.imports.contains("java.util.List"))
        assertTrue(testClass.imports.contains("java.util.Map"))
        
        // Métodos
        assertEquals(5, testClass.methods.size)
        val methodNames = testClass.methods.map { it.name }
        assertTrue(methodNames.contains("getName"))
        assertTrue(methodNames.contains("setName"))
        assertTrue(methodNames.contains("processItems"))
        
        // Campos
        assertEquals(3, testClass.fields.size)
        val fieldNames = testClass.fields.map { it.name }
        assertTrue(fieldNames.contains("name"))
        assertTrue(fieldNames.contains("count"))
        assertTrue(fieldNames.contains("items"))
        
        // Parâmetros do método processItems
        val processMethod = testClass.methods.find { it.name == "processItems" }
        assertNotNull(processMethod)
        assertEquals(2, processMethod!!.parameters.size)
        assertEquals("input", processMethod.parameters[0].name)
        assertEquals("config", processMethod.parameters[1].name)
    }
}