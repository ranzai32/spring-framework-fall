package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

// task 3 - autowiring через поля
@Component
public class AutowiredStore {
    @Autowired
    @Qualifier("item1")
    private Item item;

    public void displayProduct() {
        System.out.println("автоподключенный товар: " + item.getName());
    }
}
