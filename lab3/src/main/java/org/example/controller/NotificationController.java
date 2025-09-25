package org.example.controller;

import org.example.event.SystemNotificationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final ApplicationEventPublisher eventPublisher;

    public NotificationController(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @PostMapping("/send")
    public String sendNotification(@RequestParam String title,
                                  @RequestParam String message,
                                  @RequestParam String type) {
        SystemNotificationEvent.NotificationType notificationType;
        try {
            notificationType = SystemNotificationEvent.NotificationType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            notificationType = SystemNotificationEvent.NotificationType.INFO;
        }

        eventPublisher.publishEvent(new SystemNotificationEvent(this, title, message, notificationType));
        return "уведомление отправлено";
    }
}
