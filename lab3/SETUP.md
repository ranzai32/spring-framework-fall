# Инструкция по запуску Lab3

## Быстрый старт

### 1. Подготовка PostgreSQL
```bash
# создание базы данных
psql -U postgres
CREATE DATABASE lab3db;
\q
```

### 2. Запуск приложения  
```bash
cd c:\study\lab3
mvn clean install
mvn spring-boot:run
```

### 3. Создание индексов (опционально, для производительности)
```bash
psql -U postgres -d lab3db -f src/main/resources/db_indexes.sql  
```

### 4. Тестирование API
Используйте файл `api-examples.http` для тестирования всех эндпоинтов.

## Демонстрация функций

### Таск 1 - Spring Events
- При создании пользователя через POST /api/users публикуется `UserCreatedEvent`
- При обновлении через PUT /api/users/{id} публикуется `UserUpdatedEvent`  
- События обрабатываются асинхронно в `UserEventListener`

### Таск 2 - Асинхронные события и уведомления
- `@Async` обработка событий в отдельном thread pool
- `SystemNotificationEvent` для системных уведомлений
- Разные типы уведомлений: INFO, WARNING, ERROR

### Таск 3 - Эффективное использование PostgreSQL
- Оптимизация HikariCP пула соединений  
- Индексы для ускорения запросов
- Нативные SQL запросы для специфичных операций
- Составные индексы для частых запросов

## Архитектура событий
```
UserService -> publishEvent -> EventListener -> AuditService -> Database
           \-> SystemNotificationEvent -> SystemNotificationListener
```

Приложение готово к использованию!
