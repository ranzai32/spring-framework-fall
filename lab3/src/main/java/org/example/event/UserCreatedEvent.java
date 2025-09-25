package org.example.event;

import org.example.model.User;
import org.springframework.context.ApplicationEvent;

// таск 1 - пользовательское событие при создании пользователя
public class UserCreatedEvent extends ApplicationEvent {

    private final User user;
    private final String message;

    public UserCreatedEvent(Object source, User user, String message) {
        super(source);
        this.user = user;
        this.message = message;
    }

    public User getUser() { return user; }
    public String getMessage() { return message; }
}
