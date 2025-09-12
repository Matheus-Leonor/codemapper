package com.example.test;

import java.util.List;
import java.util.Map;

public class TestClass {
    private String name;
    private int count;
    public List<String> items;
    
    public TestClass() {
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int processItems(List<String> input, Map<String, Integer> config) {
        return input.size() + config.size();
    }
    
    private boolean isValid(String value) {
        return value != null && !value.isEmpty();
    }
}