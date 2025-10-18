# Blog App

Spring Web MVC приложение с Embed Tomcat для управления блогом.

## Описание

Это приложение предоставляет REST API для управления постами блога с полной CRUD функциональностью.

## Технологии

- Java 17
- Spring Boot 3.2.0
- Spring Web MVC
- Embed Tomcat
- Maven

## Запуск

```bash
mvn spring-boot:run
```

Приложение будет доступно по адресу: http://localhost:8080

## API Endpoints

- `GET /api/posts` - получить все посты
- `GET /api/posts/{id}` - получить пост по ID
- `POST /api/posts` - создать новый пост
- `DELETE /api/posts/{id}` - удалить пост по ID

## Примеры запросов

### Создание поста
```bash
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{"title": "Новый пост", "content": "Содержимое поста"}'
```

### Получение всех постов
```bash
curl http://localhost:8080/api/posts
```

### Получение поста по ID
```bash
curl http://localhost:8080/api/posts/1
```

### Удаление поста
```bash
curl -X DELETE http://localhost:8080/api/posts/1
```
