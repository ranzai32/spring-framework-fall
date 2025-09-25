package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Store {
    private Item item;

    // task 2 - constructor injection
    @Autowired
    public Store(Item item) {
        this.item = item;
    }

    public void showItem() {
        System.out.println("магазин продает: " + item.getName() + " за " + item.getPrice());
    }
}
