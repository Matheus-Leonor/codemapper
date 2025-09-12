package com.example;

import java.util.List;
import java.util.Optional;

public interface UserService {
    
    User findById(long id);
    
    Optional<User> findByName(String name);
    
    List<User> findAll();
    
    void save(User user);
    
    void delete(long id);
    
    default boolean isValidUser(User user) {
        return user != null && user.getName() != null && !user.getName().isEmpty();
    }
    
    static UserService createDefault() {
        return new UserServiceImpl();
    }
}