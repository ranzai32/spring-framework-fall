package org.example.event.listener;

import org.example.event.SystemNotificationEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

// таск 2 - слушатель системных уведомлений
@Component
public class SystemNotificationListener {

    private static final Logger logger = LoggerFactory.getLogger(SystemNotificationListener.class);

    @EventListener
    @Async
    public void handleSystemNotification(SystemNotificationEvent event) {
        logger.info("получено системное уведомление [{}]: {} - {}",
            event.getType(), event.getTitle(), event.getMessage());

        // здесь можно добавить отправку уведомлений в внешние системы
        switch (event.getType()) {
            case ERROR -> handleErrorNotification(event);
            case WARNING -> handleWarningNotification(event);
            case INFO -> handleInfoNotification(event);
        }
    }

    private void handleErrorNotification(SystemNotificationEvent event) {
        logger.error("критическая ошибка: {}", event.getMessage());
        // отправка уведомления администраторам
    }

    private void handleWarningNotification(SystemNotificationEvent event) {
        logger.warn("предупреждение: {}", event.getMessage());
    }

    private void handleInfoNotification(SystemNotificationEvent event) {
        logger.info("информация: {}", event.getMessage());
    }
}
