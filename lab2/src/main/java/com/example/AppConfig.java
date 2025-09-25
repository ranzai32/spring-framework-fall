package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    // task 2 - constructor injection через конфигурацию
    @Bean
    public Item item1() {
        return new ItemImpl1();
    }

    @Bean
    public Store store() {
        return new Store(item1());
    }

    // task 4 - bean scopes
    @Bean
    @Scope("singleton")
    public Item singletonItem() {
        return new ItemImpl1();
    }

    @Bean
    @Scope("prototype")
    public Item prototypeItem() {
        return new ItemImpl2();
    }
}
