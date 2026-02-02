# Payment CRUD Application (Spring Boot)

This is a simple Spring Boot application that demonstrates CRUD (Create, Read, Update, Delete) operations for a Payment object.

## Technologies Used

- Java 17
- Spring Boot
- Maven
- REST APIs
- In-memory storage (for POC)

## Features

- Create a payment
- Get all payments
- Get payment by ID
- Update payment
- Delete payment

## API Endpoints

| Method | Endpoint       | Description       |
| ------ | -------------- | ----------------- |
| POST   | /payments      | Create payment    |
| GET    | /payments      | Get all payments  |
| GET    | /payments/{id} | Get payment by ID |
| PUT    | /payments/{id} | Update payment    |
| DELETE | /payments/{id} | Delete payment    |

## How to Run

```bash
mvn spring-boot:run
```
