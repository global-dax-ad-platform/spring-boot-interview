# Pair Programming Interview

## Overview

This is a simplified Spring Boot application representing an ordering system. The core entities are:

- **Basket**: A customer's basket that groups several items together. It has a status, a delivery type, and belongs to a customer.
- **Item**: An individual line item within a basket. It has a name, a quantity, and a price.

Data is stored in-memory (no database required) and the application exposes REST endpoints to manage baskets and items. The focus of this exercise is on implementing business logic and validation rules, as well as writing unit tests to ensure correctness.

## Repo Structure

```
src/
├── main/java/com/global/dax/interview/
│   ├── InterviewApplication.java       # Spring Boot entry point
│   ├── model/
│   ├── repository/                     # In-memory repositories
│   ├── service/
│   ├── validation/
│   ├── exception/
│   └── web/
└── test/java/com/global/dax/interview/web/
```

## Build

```bash
./gradlew build
```

## Run Tests

```bash
./gradlew test
```

## Start the App

```bash
./gradlew bootRun
```

The application starts on `http://localhost:8080`.