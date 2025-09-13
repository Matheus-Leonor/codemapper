package com.example

import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun findById(id: Long): User?
    suspend fun findAll(): Flow<User>
    suspend fun save(user: User): User
    suspend fun delete(id: Long)
    
    companion object {
        fun create(): UserRepository = UserRepositoryImpl()
    }
}

class UserRepositoryImpl : UserRepository {
    private val users = mutableMapOf<Long, User>()
    
    override suspend fun findById(id: Long): User? {
        return users[id]
    }
    
    override suspend fun findAll(): Flow<User> {
        TODO("Not yet implemented")
    }
    
    override suspend fun save(user: User): User {
        users[user.id] = user
        return user
    }
    
    override suspend fun delete(id: Long) {
        users.remove(id)
    }
}