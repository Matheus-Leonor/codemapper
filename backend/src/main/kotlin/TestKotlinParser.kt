import KotlinLexer
import KotlinParser
import com.codemapper.analysis.visitors.KotlinClassVisitor
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream

fun main() {
    println("🚀 Testando parser Kotlin...")
    
    val kotlinCode = """
        package com.example
        
        import kotlinx.coroutines.flow.Flow
        
        data class User(
            val id: Long,
            val name: String,
            private val email: String
        ) {
            fun isValid(): Boolean = email.contains("@")
            
            companion object {
                fun create(name: String, email: String): User {
                    return User(System.currentTimeMillis(), name, email)
                }
            }
        }
        
        enum class Status(val code: Int) {
            ACTIVE(1),
            INACTIVE(0),
            PENDING(2);
            
            fun isActive(): Boolean = this == ACTIVE
        }
        
        interface UserRepository {
            suspend fun findById(id: Long): User?
            suspend fun save(user: User): User
        }
    """.trimIndent()
    
    try {
        // Parse ANTLR
        val lexer = KotlinLexer(CharStreams.fromString(kotlinCode))
        val tokens = CommonTokenStream(lexer)
        val parser = KotlinParser(tokens)
        val tree = parser.kotlinFile()
        
        // Visitor
        val visitor = KotlinClassVisitor("Test.kt")
        visitor.visit(tree)
        val classes = visitor.getClasses()
        
        println("✅ Classes encontradas: ${classes.size}")
        
        classes.forEachIndexed { index, classInfo ->
            println("\n--- Classe ${index + 1} ---")
            println("📝 Nome: ${classInfo.name}")
            println("📦 Package: ${classInfo.packageName}")
            println("🏷️ Modifiers: ${classInfo.modifiers}")
            println("📥 Imports: ${classInfo.imports}")
            println("🔧 Métodos: ${classInfo.methods.map { it.name }}")
            println("📋 Fields: ${classInfo.fields.map { "${it.name}: ${it.type}" }}")
            println("🔗 Superclass: ${classInfo.superclass}")
            println("🔌 Interfaces: ${classInfo.interfaces}")
        }
        
    } catch (e: Exception) {
        println("❌ Erro no parser: ${e.message}")
        e.printStackTrace()
    }
}