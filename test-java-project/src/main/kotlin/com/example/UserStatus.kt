package com.example

enum class UserStatus(val displayName: String, val priority: Int) {
    ACTIVE("Active User", 1),
    INACTIVE("Inactive User", 0),
    BANNED("Banned User", -1),
    PENDING("Pending Approval", 2);
    
    fun isValid(): Boolean = this != BANNED
    
    companion object {
        fun fromString(status: String): UserStatus? {
            return values().find { it.name.equals(status, ignoreCase = true) }
        }
    }
}