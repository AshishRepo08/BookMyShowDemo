# BookMyShow Demo

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-Database-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-Educational-lightgrey.svg)](#)

A backend learning project that recreates core security and authentication capabilities used in a ticket-booking platform. It is built with Spring Boot and MySQL and demonstrates user registration, password hashing, database-backed authentication, JWT-based authorization, and global exception handling.

## Introduction

BookMyShow Demo is a practice project for strengthening Spring Boot interview skills and backend development fundamentals. The current implementation starts with the most important foundation of a booking platform: secure user identity and authentication.

The project is organized as a layered Spring application:

- **Controllers** - expose REST API endpoints
- **Services** - contain registration and authentication logic
- **Repositories** - communicate with MySQL through Spring Data JPA
- **Entities** - define persisted users and the future-ready movie model
- **Security configuration** - manages password encoding and request authorization
- **JWT components** - generate, validate, and apply access tokens

## What It Does Right Now

- Registers users through `POST /register`
- Stores unique usernames in the `users` MySQL table
- Hashes passwords with BCrypt before persistence
- Loads registered users through Spring Security's `UserDetailsService`
- Supports username/password authentication
- Generates a JWT with a 30-minute expiration period
- Secures protected endpoints with a `Bearer` token
- Provides a public welcome endpoint
- Uses stateless session management for API authentication
- Includes a movie entity for future movie and venue data
- Provides basic global exception handling for user-not-found errors

### Available API Endpoints

| Method | Endpoint | Access | Description |
|---|---|---|---|
| `GET` | `/bookmyshow/welcome` | Public | Returns a welcome message |
| `POST` | `/register` | Public | Registers a new user |
| `POST` | `/jwt/login` | Public | Authenticates a user and returns a JWT |
| `GET` | `/bookmyshow/book` | Authenticated | Confirms the currently authenticated username |

## Tech Stack

- Java 17
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Security
- Spring Data JPA / Hibernate
- JSON Web Tokens with JJWT 0.12.6
- MySQL Connector/J
- MySQL
- Lombok
- Maven
- JUnit / Spring Boot Test

## Getting Started

### Prerequisites

- JDK 17 or later
- Maven 3.6+ or the included Maven Wrapper
- A running MySQL Server instance

### 1. Create the database

```sql
CREATE DATABASE bookMyShowDB;
```

### 2. Configure MySQL

Update `src/main/resources/application.properties` with your local database credentials:

```properties
spring.application.name=BookMyShowDemo
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/bookMyShowDB
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Do not commit real database passwords or production secrets. Prefer environment variables or a secret manager before deploying the application.

### 3. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

The API starts on `http://localhost:8080`.

## API Usage

### Register a user

```bash
curl -X POST http://localhost:8080/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "ashish",
    "password": "StrongPassword123",
    "firstName": "Ashish",
    "lastName": "Kumar",
    "isActive": true
  }'
```

Usernames must be unique.

### Log in and receive a JWT

```bash
curl -X POST http://localhost:8080/jwt/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "ashish",
    "password": "StrongPassword123"
  }'
```

The response is a JWT string.

### Access a protected endpoint

```bash
curl http://localhost:8080/bookmyshow/book \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## What Is Coming in the Future

Planned features are designed to turn this authentication project into a realistic movie-ticket booking backend:

- Movie listing and search endpoints
- Theater and screen management
- Show timings and seat layouts
- Seat availability and locking
- Ticket reservation and booking workflows
- Payment and refund integration
- Booking history and cancellations
- Role-based authorization for users and administrators
- City and venue discovery
- User profile management
- Refresh tokens and logout support
- Swagger/OpenAPI documentation
- Docker Compose setup for the application and MySQL
- Automated unit, integration, and security tests
- Production-ready configuration and deployment

## Suggested Enhancements from AI

### Security

- Move JWT signing keys and database credentials to environment variables or a secret manager
- Use strong, external JWT configuration and key rotation
- Add token issuance and expiration error responses instead of plain text failures
- Add refresh tokens, secure logout, and token revocation
- Return a proper `401 Unauthorized` for invalid credentials
- Add request validation with Jakarta Bean Validation
- Enforce password complexity and account lockout policies
- Add CORS configuration with an explicit frontend allowlist
- Add rate limiting to registration and login endpoints

### API and Data Design

- Introduce DTO request and response models instead of exposing JPA entities
- Replace the generated movie fields with normalized entities for movies, theaters, screens, shows, seats, and bookings
- Add pagination and sorting to collection endpoints
- Implement optimistic locking or database constraints for concurrent seat booking
- Add unique and foreign-key constraints for bookings and seat reservations
- Replace `findByUsername` lookups with `Optional`-returning repository methods
- Add flyway or Liquibase for versioned database migrations

### Reliability and Quality

- Add service-level and controller-level unit tests
- Use Testcontainers for repeatable MySQL integration tests
- Add dedicated JWT validation tests
- Add global exception handling that returns consistent API error bodies
- Replace `System.out.println` calls with structured application logging
- Add Spring Actuator health and metrics endpoints
- Configure profiles for local, test, and production environments

### Product Features

- Search movies by city, language, genre, theater, or show time
- Implement real-time seat selection and temporary holds
- Send booking confirmations through email or SMS
- Support waitlists and cancellations
- Add reviews and ratings
- Build an admin panel for managing movies, venues, shows, and inventory
- Add Redis caching for frequently accessed movie and show data

## Project Structure

```text
src/main/java/com/example/BookMyShowDemo
├── controller
├── customExceptions
├── entity
├── exceptionHandler
├── jwtImplementation
│   ├── controller
│   ├── dto
│   ├── filter
│   ├── securityConfigurations
│   └── service
├── repository
├── securityConfigurations
└── service
```

## Testing

Run the test suite:

```powershell
.\mvnw.cmd test
```

The current suite includes a Spring context-load test. Most of the roadmap work will benefit from additional unit, integration, and security tests.

## Contributing

This repository is primarily a personal learning project. Contributions should be small and focused, with tests covering new behavior.

## Acknowledgement

This project is inspired by the core concepts behind a movie-ticket booking platform and is intended for educational use rather than as a production-ready clone.
