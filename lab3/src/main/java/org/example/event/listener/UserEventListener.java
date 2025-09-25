package org.example.event.listener;

import org.example.event.UserCreatedEvent;
import org.example.event.UserUpdatedEvent;
import org.example.service.AuditService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

// таск 1 и 2 - слушатели событий с асинхронной обработкой
@Component
public class UserEventListener {

    private static final Logger logger = LoggerFactory.getLogger(UserEventListener.class);
    private final AuditService auditService;

    public UserEventListener(AuditService auditService) {
        this.auditService = auditService;
    }

    @EventListener
    @Async
    public void handleUserCreated(UserCreatedEvent event) {
        logger.info("обработка события создания пользователя: {}", event.getUser().getName());

        // записываем в аудит лог
        auditService.logAction("User", event.getUser().getId(), "CREATED",
            "пользователь " + event.getUser().getName() + " создан");

        // эмуляция отправки email
        simulateEmailSending(event.getUser().getEmail(), "добро пожаловать!");
    }

    @EventListener
    public void handleUserUpdated(UserUpdatedEvent event) {
        logger.info("пользователь обновлен: {} -> {}",
            event.getOldUser().getName(), event.getUser().getName());

        // записываем изменения в аудит
        String details = String.format("пользователь изменен: %s -> %s",
            event.getOldUser().getName(), event.getUser().getName());
        auditService.logAction("User", event.getUser().getId(), "UPDATED", details);
    }

    private void simulateEmailSending(String email, String message) {
        try {
            Thread.sleep(1000); // эмуляция отправки email
            logger.info("email отправлен на {}: {}", email, message);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
