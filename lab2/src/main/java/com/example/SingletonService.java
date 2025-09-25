package com.example;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton") // один экземпляр на весь контекст
public class SingletonService {
    private String id = "singleton-service";

    public String getId() {
        return id;
    }
}
