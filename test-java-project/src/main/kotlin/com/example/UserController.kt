package com.example

data class CreateUserRequest(
    val name: String,
    val email: String,
    val age: Int
)

sealed class UserResponse {
    data class Success(val user: User) : UserResponse()
    data class Error(val message: String) : UserResponse()
    object NotFound : UserResponse()
}

class UserController(
    private val userRepository: UserRepository,
    private val userValidator: UserValidator = UserValidator()
) {
    
    suspend fun createUser(request: CreateUserRequest): UserResponse {
        return try {
            if (!userValidator.isValid(request)) {
                return UserResponse.Error("Invalid user data")
            }
            
            val user = User(
                id = generateId(),
                name = request.name,
                email = request.email,
                age = request.age
            )
            
            val savedUser = userRepository.save(user)
            UserResponse.Success(savedUser)
        } catch (e: Exception) {
            UserResponse.Error(e.message ?: "Unknown error")
        }
    }
    
    suspend fun getUser(id: Long): UserResponse {
        return userRepository.findById(id)?.let { user ->
            UserResponse.Success(user)
        } ?: UserResponse.NotFound
    }
    
    private fun generateId(): Long = System.currentTimeMillis()
}

class UserValidator {
    fun isValid(request: CreateUserRequest): Boolean {
        return request.name.isNotBlank() && 
               request.email.contains("@") && 
               request.age > 0
    }
}