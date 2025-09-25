package com.example;

public class ItemImpl1 implements Item {
    @Override
    public String getName() {
        return "товар 1";
    }

    @Override
    public double getPrice() {
        return 100.0;
    }
}
