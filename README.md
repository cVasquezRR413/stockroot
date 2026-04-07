# Stockroot

A Spring Boot REST API for managing grocery store inventory, built as a portfolio project
modeled after a real organic grocery retailer's needs.

Currently uses an H2 in-memory database for development and demo purposes,
with the intention of migrating to PostgreSQL for production use.

## Tech Stack

- Java 17
- Spring Boot 3.5
- Spring Data JPA / Hibernate
- Spring Security (HTTP Basic Auth)
- H2 In-Memory Database
- JUnit 5 / Mockito

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA
3. Run `StockrootApplication.java`
4. API will be available at `http://localhost:8080`

**Credentials:** username `admin`, password `stockroot123`

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /products | Get all products |
| GET | /products/{id} | Get product by ID |
| POST | /products | Create a new product |
| PUT | /products/{id} | Update a product |
| DELETE | /products/{id} | Delete a product |
| GET | /products/low-stock | Get products below stock threshold |

## Project Structure
```
src/
├── main/
│   ├── java/com/stockroot/inventory/
│   │   ├── config/          # Security configuration
│   │   ├── controller/      # REST endpoints
│   │   ├── model/           # JPA entities (Category, Product)
│   │   ├── repository/      # Spring Data JPA interfaces
│   │   ├── service/         # Business logic
│   │   └── StockrootApplication.java
│   └── resources/
│       ├── application.properties
│       └── data.sql         # Seed data
└── test/
    └── java/com/stockroot/inventory/
        └── service/         # Unit tests
```

## Notes

- Low stock threshold is configurable via `app.inventory.low-stock-threshold` in
  `application.properties` (default: 10 units)
- H2 console available at `http://localhost:8080/h2-console` when running locally
- Database resets on every restart (in-memory) — seed data is loaded automatically
  from `data.sql`