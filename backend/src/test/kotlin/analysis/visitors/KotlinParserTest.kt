package com.codemapper.analysis.visitors

import KotlinLexer
import KotlinParser
import com.codemapper.analysis.visitors.KotlinClassVisitor
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class KotlinParserTest {
    
    @Test
    fun `should parse simple Kotlin class`() {
        val kotlinCode = """
            package com.example
            
            import kotlinx.coroutines.flow.Flow
            
            data class User(
                val id: Long,
                val name: String,
                val email: String
            ) {
                fun isValid(): Boolean = email.contains("@")
                
                companion object {
                    fun create(name: String, email: String): User {
                        return User(System.currentTimeMillis(), name, email)
                    }
                }
            }
        """.trimIndent()
        
        // Parse ANTLR
        val lexer = KotlinLexer(CharStreams.fromString(kotlinCode))
        val tokens = CommonTokenStream(lexer)
        val parser = KotlinParser(tokens)
        val tree = parser.kotlinFile()
        
        // Visitor
        val visitor = KotlinClassVisitor("User.kt")
        visitor.visit(tree)
        val classes = visitor.getClasses()
        
        // Validações
        assertEquals(1, classes.size)
        
        val userClass = classes[0]
        assertEquals("User", userClass.name)
        assertEquals("com.example", userClass.packageName)
        assertTrue(userClass.modifiers.contains("data"))
        
        // Verificar se capturou imports
        assertTrue(userClass.imports.contains("kotlinx.coroutines.flow.Flow"))
        
        println("✅ Classe capturada: ${userClass.name}")
        println("📦 Package: ${userClass.packageName}")
        println("🏷️ Modifiers: ${userClass.modifiers}")
        println("📥 Imports: ${userClass.imports}")
        println("🔧 Methods: ${userClass.methods.map { it.name }}")
        println("📋 Fields: ${userClass.fields.map { it.name }}")
    }
    
    @Test 
    fun `should parse Kotlin enum`() {
        val kotlinCode = """
            package com.example
            
            enum class Status(val code: Int) {
                ACTIVE(1),
                INACTIVE(0),
                PENDING(2);
                
                fun isActive(): Boolean = this == ACTIVE
            }
        """.trimIndent()
        
        val lexer = KotlinLexer(CharStreams.fromString(kotlinCode))
        val tokens = CommonTokenStream(lexer)
        val parser = KotlinParser(tokens)
        val tree = parser.kotlinFile()
        
        val visitor = KotlinClassVisitor("Status.kt")
        visitor.visit(tree)
        val classes = visitor.getClasses()
        
        assertEquals(1, classes.size)
        val enumClass = classes[0]
        assertEquals("Status", enumClass.name)
        assertTrue(enumClass.modifiers.contains("enum"))
        
        println("✅ Enum capturado: ${enumClass.name}")
        println("🏷️ Modifiers: ${enumClass.modifiers}")
    }
}