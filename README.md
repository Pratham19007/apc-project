# APC Project

A simple Spring Boot Maven multi-module project with two modules:
- `user-module`: User web app with Thymeleaf UI
- `admin-module`: Admin web app with Thymeleaf UI

Both use H2 in-memory database for easy setup.

## Requirements
- Java 17+
- Maven 3.6+

## How to Build & Run

1. Build the project:
   ```
mvn clean install
   ```
2. Run user module:
   ```
mvn -pl user-module spring-boot:run
   ```
3. Run admin module:
   ```
mvn -pl admin-module spring-boot:run
   ```

## Access
- User: http://localhost:8080/user/home
- Admin: http://localhost:8081/admin/home
