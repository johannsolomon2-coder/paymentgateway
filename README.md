# Mock Payment Gateway API

A RESTful mock payment gateway built with **Java**, **Spring Boot**, **Spring Data JPA**, and **MySQL**, featuring idempotency handling and request validation.

## Features
- **Create & Fetch Payments:** Simulate payment creation (`SUCCESS` / `FAILED`) and fetch payment details by ID.
- **Idempotency:** Prevents duplicate charges when a request with the same `idempotencyKey` is sent again.
- **Input Validation & Error Handling:** Validates incoming fields and returns clear `400 Bad Request` error messages via a global exception handler.

## Tech Stack
- Java, Spring Boot, Spring Web, Spring Data JPA, Bean Validation (Jakarta)
- MySQL
- Maven

## Configuration
Set the database password using an environment variable (`DB_PASSWORD`) rather than hardcoding credentials:
- `spring.datasource.url=jdbc:mysql://localhost:3306/paymentdb`
- `spring.datasource.username=root`
- `spring.datasource.password=${DB_PASSWORD}`

## API Endpoints
- `POST /api/payments` — Create a payment (supports `idempotencyKey`)
- `GET /api/payments/{id}` — Fetch payment details by ID
