# IntraSupport Backend

Spring Boot 3 API for internal IT ticket tracking.

## Stack
- Java 21
- Spring Web, Data JPA, Validation, Security
- JWT authentication
- MariaDB/MySQL

## Packages
- `controller`: REST endpoints
- `dto`: request/response objects
- `entity`: JPA entities
- `repository`: data access
- `service`: business logic
- `mapper`: entity to DTO conversion
- `security`: JWT, auth filter, user details
- `exception`: centralized error handling
- `config`: security and seed configuration

## Configuration
Edit `src/main/resources/application.yml` for DB credentials.

## Launch
```bash
mvn spring-boot:run
```

## Validation and errors
- Jakarta validation annotations on DTOs
- Centralized exceptions via `@ControllerAdvice`

## Seed data
Loaded automatically at startup if DB is empty.
