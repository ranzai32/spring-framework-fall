package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan
public class MainApp {
    public static void main(String[] args) {
        // task 1 - без spring (inversion of control)
        System.out.println("=== Task 1: без spring ===");
        StoreWithoutSpring oldStore = new StoreWithoutSpring();
        oldStore.showItem();

        // создание spring контекста
        ApplicationContext context = new AnnotationConfigApplicationContext(MainApp.class, AppConfig.class);

        // task 2 - constructor injection
        System.out.println("\n=== Task 2: constructor injection ===");
        Store store = context.getBean(Store.class);
        store.showItem();

        // task 3 - autowiring (field injection и setter injection)
        System.out.println("\n=== Task 3: autowiring ===");
        AutowiredStore autoStore = context.getBean(AutowiredStore.class);
        autoStore.displayProduct();

        SetterInjectionStore setterStore = context.getBean(SetterInjectionStore.class);
        setterStore.showProduct();

        // task 4 - bean scopes
        System.out.println("\n=== Task 4: bean scopes ===");

        // singleton - один экземпляр
        Item singleton1 = context.getBean("singletonItem", Item.class);
        Item singleton2 = context.getBean("singletonItem", Item.class);
        System.out.println("singleton одинаковые объекты: " + (singleton1 == singleton2));

        // prototype - каждый раз новый
        Item prototype1 = context.getBean("prototypeItem", Item.class);
        Item prototype2 = context.getBean("prototypeItem", Item.class);
        System.out.println("prototype разные объекты: " + (prototype1 != prototype2));

        // демонстрация scope на сервисах
        PrototypeService proto1 = context.getBean(PrototypeService.class);
        PrototypeService proto2 = context.getBean(PrototypeService.class);
        System.out.println("prototype сервис 1: " + proto1.getId());
        System.out.println("prototype сервис 2: " + proto2.getId());
    }
}

// === Task 1: без spring ===
//обычный магазин: товар 1
//
//=== Task 2: constructor injection ===
//магазин продает: товар 1 за 100.0
//
//=== Task 3: autowiring ===
//автоподключенный товар: товар 1
//setter injection магазин: товар 1
//
//=== Task 4: bean scopes ===
//singleton одинаковые объекты: true
//prototype разные объекты: true
//prototype сервис 1: service-1758820627553
//prototype сервис 2: service-1758820627556