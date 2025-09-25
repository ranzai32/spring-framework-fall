package org.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

// таск 3 - конфигурация для эффективного использования postgres
@Configuration
@EnableJpaRepositories(basePackages = "org.example.repository")
@EnableTransactionManagement
public class DatabaseConfig {

    // дополнительные настройки для оптимизации работы с postgres
    // уже настроены в application.properties
}
