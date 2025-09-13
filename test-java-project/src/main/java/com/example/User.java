package com.example;

import java.util.List;
import java.util.ArrayList;

public class User extends BaseEntity implements Serializable, Comparable<User> {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;
    public final List<String> roles;
    protected static boolean isActive = true;
    
    public User() {
        this.roles = new ArrayList<>();
    }
    
    public User(String name, int age) {
        this();
        this.name = name;
        this.age = age;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    protected void setAge(int age) {
        this.age = age;
    }
    
    private static boolean validateAge(int age) {
        return age > 0 && age < 150;
    }
    
    @Override
    public int compareTo(User other) {
        return this.name.compareTo(other.name);
    }
}