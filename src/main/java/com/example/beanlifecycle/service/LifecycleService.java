package com.example.beanlifecycle.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

@Service
public class LifecycleService {

    public LifecycleService() {
        System.out.println("1️ Constructor: Bean is created");
    }

    @PostConstruct
    public void init() {
        System.out.println("2️ @PostConstruct: After dependencies are injected");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("5 @PreDestroy: Before bean is destroyed");
    }

    public String message() {
        return "Bean Lifecycle Demo running!";
    }
}
