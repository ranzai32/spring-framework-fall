package org.example.event;

import org.springframework.context.ApplicationEvent;

// таск 2 - системное событие для уведомлений
public class SystemNotificationEvent extends ApplicationEvent {

    private final String title;
    private final String message;
    private final NotificationType type;

    public enum NotificationType {
        INFO, WARNING, ERROR
    }

    public SystemNotificationEvent(Object source, String title, String message, NotificationType type) {
        super(source);
        this.title = title;
        this.message = message;
        this.type = type;
    }

    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public NotificationType getType() { return type; }
}
