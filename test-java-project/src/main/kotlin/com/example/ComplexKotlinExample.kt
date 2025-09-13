package com.example.advanced

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

// Sealed class
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
    
    companion object {
        fun <T> success(data: T): Result<T> = Success(data)
        fun error(message: String): Result<Nothing> = Error(message)
        fun loading(): Result<Nothing> = Loading
    }
}

// Data class with validation
data class User(
    val id: Long,
    val name: String,
    val email: String,
    private val internalToken: String = ""
) {
    
    init {
        require(email.contains("@")) { "Invalid email format" }
    }
    
    fun isValid(): Boolean = name.isNotBlank() && email.contains("@")
    
    companion object {
        private const val DEFAULT_TOKEN = "default"
        
        fun create(name: String, email: String): User {
            return User(
                id = System.currentTimeMillis(),
                name = name,
                email = email,
                internalToken = DEFAULT_TOKEN
            )
        }
    }
}

// Extension functions
fun String.isValidEmail(): Boolean = this.contains("@") && this.contains(".")

fun User.toDisplayString(): String = "$name ($email)"

fun <T> List<T>.second(): T = this[1]

// Interface with default methods
interface UserRepository {
    suspend fun findById(id: Long): Result<User>
    suspend fun save(user: User): Result<User>
    suspend fun findAll(): Flow<User>
    
    // Default method
    fun validateUser(user: User): Boolean = user.isValid()
}

// Implementation with delegation
class UserRepositoryImpl(
    private val dataSource: UserDataSource
) : UserRepository {
    
    override suspend fun findById(id: Long): Result<User> {
        return try {
            val user = dataSource.getUser(id)
            if (user != null) {
                Result.success(user)
            } else {
                Result.error("User not found")
            }
        } catch (e: Exception) {
            Result.error(e.message ?: "Unknown error")
        }
    }
    
    override suspend fun save(user: User): Result<User> {
        return if (validateUser(user)) {
            try {
                dataSource.saveUser(user)
                Result.success(user)
            } catch (e: Exception) {
                Result.error("Failed to save user: ${e.message}")
            }
        } else {
            Result.error("Invalid user data")
        }
    }
    
    override suspend fun findAll(): Flow<User> {
        return flowOf() // Simplified
    }
}

// Abstract class
abstract class BaseService {
    abstract fun initialize(): Boolean
    
    open fun cleanup() {
        println("Base cleanup")
    }
}

// Enum class with methods
enum class UserRole(val displayName: String, val level: Int) {
    ADMIN("Administrator", 100) {
        override fun canModifyUsers(): Boolean = true
        override fun canViewReports(): Boolean = true
    },
    MANAGER("Manager", 50) {
        override fun canModifyUsers(): Boolean = true
        override fun canViewReports(): Boolean = true
    },
    USER("Regular User", 10) {
        override fun canModifyUsers(): Boolean = false
        override fun canViewReports(): Boolean = false
    };
    
    abstract fun canModifyUsers(): Boolean
    abstract fun canViewReports(): Boolean
    
    companion object {
        fun fromLevel(level: Int): UserRole? {
            return values().find { it.level == level }
        }
    }
}

// Object (singleton)
object UserCache {
    private val cache = mutableMapOf<Long, User>()
    
    fun put(user: User) {
        cache[user.id] = user
    }
    
    fun get(id: Long): User? = cache[id]
    
    fun clear() {
        cache.clear()
    }
}

// Interface for data source
interface UserDataSource {
    suspend fun getUser(id: Long): User?
    suspend fun saveUser(user: User)
}

// Generic class
class Repository<T>(private val items: MutableList<T> = mutableListOf()) {
    
    fun add(item: T) {
        items.add(item)
    }
    
    fun find(predicate: (T) -> Boolean): T? {
        return items.find(predicate)
    }
    
    fun getAll(): List<T> = items.toList()
}