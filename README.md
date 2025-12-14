# Order Enricher Microservice

## Overview
This Spring Boot microservice receives raw order events, enriches them with customer and product data, persists them in PostgreSQL, and exposes enriched orders via a REST API. Optionally, Redis is used for caching recent orders.

## Endpoints
- `POST /orders`: Submit a raw order (orderId, customerId, productIds, timestamp)
- `GET /orders/{orderId}`: Retrieve an enriched order
- `GET /orders?customerId=X` or `GET /orders?productId=Y`: Filter orders by customer or product

## Setup Instructions
### Docker Setup (Recommended)
1. Build the Spring Boot JAR:
  ```bash
  mvn clean package
  ```
2. Start all services (app, PostgreSQL, Redis):
  ```bash
  docker-compose up --build
  ```
3. The app will be available at `http://localhost:8080`.
4. Test endpoints using Postman or cURL (see below).

### Local Setup (Optional)
1. Ensure PostgreSQL and Redis are running locally (default config: user `postgres`, password `postgres`).
2. Build and run the app:
  ```bash
  mvn clean spring-boot:run
  ```
3. Test endpoints using Postman or cURL (see below).

## Example cURL
```
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{"orderId":"ORD1","customerId":"CUST1","productIds":["PROD1","PROD2"],"timestamp":"2025-08-18T12:00:00Z"}'

curl http://localhost:8080/orders/ORD1
curl http://localhost:8080/orders?customerId=CUST1
curl http://localhost:8080/orders?productId=PROD1
```

## Trade-offs & Optimizations
- In-memory mock services for customer/product enrichment (replace with real services in production).
- Redis cache for fast retrieval of recent orders.
- JPA auto-ddl for easy setup (use migrations in production).
- Simple error handling for brevity.

## Tests
Unit tests are recommended for controller, service, and repository layers.
