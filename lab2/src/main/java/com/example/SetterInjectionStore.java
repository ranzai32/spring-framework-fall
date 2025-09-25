package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

// task 3 - autowiring через setter
@Component
public class SetterInjectionStore {
    private Item item;

    public SetterInjectionStore() {
    }

    @Autowired
    @Qualifier("item1")
    public void setItem(Item item) {
        this.item = item;
    }

    public void showProduct() {
        System.out.println("setter injection магазин: " + item.getName());
    }
}
