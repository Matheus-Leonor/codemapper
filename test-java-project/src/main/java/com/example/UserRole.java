package com.example;

public enum UserRole {
    ADMIN("Administrator", 100),
    USER("Regular User", 10),
    GUEST("Guest User", 1);
    
    private final String displayName;
    private final int priority;
    
    UserRole(String displayName, int priority) {
        this.displayName = displayName;
        this.priority = priority;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public int getPriority() {
        return priority;
    }
    
    public static UserRole fromString(String role) {
        for (UserRole r : values()) {
            if (r.name().equalsIgnoreCase(role)) {
                return r;
            }
        }
        return GUEST;
    }
}