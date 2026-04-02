package com.example.demo.service;

public class TodoNotFoundException extends RuntimeException {

    public TodoNotFoundException(Integer id) {
        super("Todo not found with id: " + id);
    }
}
