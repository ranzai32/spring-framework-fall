package org.example;

import org.example.model.User;
import org.example.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class Lab3ApplicationTests {

    @Autowired
    private UserService userService;

    @Test
    void contextLoads() {
        // проверка загрузки контекста spring
        assertNotNull(userService);
    }

    @Test
    void testUserCreation() {
        // таск 1 - тест создания пользователя с событием
        User user = new User("Тест Пользователь", "test@example.com");
        User savedUser = userService.createUser(user);

        assertNotNull(savedUser.getId());
        assertEquals("Тест Пользователь", savedUser.getName());
        assertEquals("test@example.com", savedUser.getEmail());
    }

    @Test
    void testDuplicateEmailThrowsException() {
        // тест валидации уникального email
        User user1 = new User("Пользователь 1", "duplicate@example.com");
        User user2 = new User("Пользователь 2", "duplicate@example.com");

        userService.createUser(user1);

        assertThrows(RuntimeException.class, () -> {
            userService.createUser(user2);
        });
    }
}
