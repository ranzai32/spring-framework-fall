# Lab3 - Spring Events, PostgreSQL Demo

## Описание проекта

Демонстрационное Spring Boot приложение, реализующее:
- **таск 1**: Spring Events для обработки пользовательских событий
- **таск 2**: Асинхронная обработка событий и системные уведомления  
- **таск 3**: Эффективное использование PostgreSQL с оптимизацией

## Функциональность

### События (Spring Events)
- `UserCreatedEvent` - событие создания пользователя
- `UserUpdatedEvent` - событие обновления пользователя  
- `SystemNotificationEvent` - системные уведомления

### REST API Эндпоинты

#### Пользователи
- `GET /api/users` - получить всех пользователей
- `POST /api/users` - создать пользователя
- `GET /api/users/{id}` - получить пользователя по ID
- `PUT /api/users/{id}` - обновить пользователя
- `DELETE /api/users/{id}` - удалить пользователя
- `GET /api/users/recent` - получить недавно созданных пользователей
- `GET /api/users/search?name=` - поиск по имени

#### Аудит
- `GET /api/audit/recent` - последние записи аудита
- `GET /api/audit/{entityType}/{entityId}` - аудит для сущности

#### Уведомления
- `POST /api/notifications/send` - отправить уведомление

#### Системные
- `GET /api/health` - статус приложения
- `GET /api/info` - информация о приложении

## Запуск

### Требования
- Java 17+
- PostgreSQL
- Maven

### Настройка базы данных
1. Создать базу данных `lab3db`
2. Настроить подключение в `application.properties`
3. Выполнить индексы из `db_indexes.sql`

### Запуск приложения
```bash
mvn spring-boot:run
```

## Примеры использования

### Создание пользователя
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Иван Петров","email":"ivan@example.com"}'
```

### Отправка уведомления
```bash
curl -X POST "http://localhost:8080/api/notifications/send?title=тест&message=тестовое сообщение&type=info"
```

## Архитектура

- **События**: асинхронная обработка через `@EventListener` и `@Async`
- **БД**: PostgreSQL с оптимизацией пула соединений HikariCP
- **Аудит**: автоматическое логирование действий через события
- **Валидация**: Bean Validation для входных данных
- **Обработка ошибок**: глобальный обработчик исключений
