package com.student.studentmanagement.component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class MessageComponent {

    @PostConstruct
    public void init() {
        System.out.println("Bean Created");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Bean Destroyed");
    }

    public String getMessage() {
        return "Welcome to Spring Boot";
    }

    /*@PostConstruct
    public void init() {
        System.out.println("Bean again Created");
    }*/

}