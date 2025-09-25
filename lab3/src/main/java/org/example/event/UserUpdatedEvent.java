package org.example.event;

import org.example.model.User;
import org.springframework.context.ApplicationEvent;

// таск 1 - событие обновления пользователя
public class UserUpdatedEvent extends ApplicationEvent {

    private final User user;
    private final User oldUser;

    public UserUpdatedEvent(Object source, User user, User oldUser) {
        super(source);
        this.user = user;
        this.oldUser = oldUser;
    }

    public User getUser() { return user; }
    public User getOldUser() { return oldUser; }
}
