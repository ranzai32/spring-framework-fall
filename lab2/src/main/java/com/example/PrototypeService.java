package com.example;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

// task 4 - различные scope для бинов
@Component
@Scope("prototype") // каждый раз новый экземпляр
public class PrototypeService {
    private String id = "service-" + System.currentTimeMillis();

    public String getId() {
        return id;
    }
}
