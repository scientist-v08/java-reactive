# Java Reactive CRUD API

A reactive REST API built using **Java 21**, **Spring Boot 3.5**, **Spring WebFlux**, **Project Reactor**, and **PostgreSQL**.

This project demonstrates how to build fully non-blocking CRUD APIs using reactive programming with `Mono` and `Flux` while following clean architecture principles.

---

## 🚀 Features

- Reactive CRUD operations
- Spring WebFlux
- Project Reactor (`Mono` & `Flux`)
- Reactive PostgreSQL access (R2DBC)
- Global exception handling
- Bean Validation
- Layered architecture
- RESTful APIs
- Lombok
- Java Records for DTOs
- Maven build

---

## 🛠️ Tech Stack

| Technology | Version |
|------------|----------|
| Java | 21 |
| Spring Boot | 3.5.x |
| Spring WebFlux | Latest |
| Project Reactor | Latest |
| Spring Data R2DBC | Latest |
| PostgreSQL | 17+ |
| Maven | 3.9+ |

---

## 📂 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.scientistv08
│   │       ├── controller
│   │       ├── service
│   │       ├── repository
│   │       ├── entity
│   │       ├── dto
│   │       ├── exception
│   └── resources
│       ├── application.yml
```

---

## 📦 Dependencies

- Spring Boot Starter WebFlux
- Spring Data R2DBC
- PostgreSQL R2DBC Driver
- Lombok
- Reactor Core

---

## Database

Example table:

```sql
CREATE TABLE products(
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    price NUMERIC(10,2),
    quantity INTEGER
);
```

---

## Running PostgreSQL

Example configuration:

```yaml
spring:
  r2dbc:
    url: r2dbc:postgresql://localhost:5432/products
    username: postgres
    password: password
```

---

## ▶️ Running the Project

Clone the repository

```bash
git clone https://github.com/scientist-v08/java-reactive.git
```

Navigate into the project

```bash
cd java-reactive
```

Run using Maven

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

---

## API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/products` | Get all products |
| POST | `/products` | Create product |

---

## Example Request

```http
POST /products
Content-Type: application/json

{
    "name": "Laptop",
    "price": 65000,
    "quantity": 5
}
```

---

## Example Response

```json
{
    "id": 1,
    "name": "Laptop",
    "price": 65000.00,
    "quantity": 5
}
```

---

## Error Response

```json
{
    "timestamp": "2026-07-11T14:22:36",
    "status": 404,
    "error": "Not Found",
    "message": "Product not found with id 10"
}
```

---

## Reactive Programming

This project uses Project Reactor's two primary publishers:

### Mono

Represents **0 or 1** value.

```java
Mono<Product>
```

### Flux

Represents **0 to N** values.

```java
Flux<Product>
```

---

## Architecture

```
Controller
      │
      ▼
Service
      │
      ▼
Repository
      │
      ▼
PostgreSQL
```

Every layer communicates using `Mono` and `Flux`, ensuring the application remains fully reactive from the HTTP request to the database.

---

## Learning Objectives

This project is intended for developers learning:

- Reactive Programming
- Spring WebFlux
- Project Reactor
- R2DBC
- Non-blocking database access
- Reactive REST API development
- Modern Java (Java 21)

---

## Contributing

Contributions are welcome.

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Open a Pull Request

---

## License

This project is licensed under the MIT License.

---

## Author

**Manoj V**

GitHub: https://github.com/scientist-v08
