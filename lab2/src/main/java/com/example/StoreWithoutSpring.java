package com.example;

// task 1 - без spring, жесткая зависимость
public class StoreWithoutSpring {
    private Item item;

    public StoreWithoutSpring() {
        item = new ItemImpl1();    // жестко задана зависимость
    }

    public void showItem() {
        System.out.println("обычный магазин: " + item.getName());
    }
}
