# product-service

Product catalog. Anyone can read products. Creating a product requires a Bearer token, which this service validates through `user-service`.

- Stack: Java 25, Spring Boot 4.1, Spring Security, Spring Data JPA, Liquibase, PostgreSQL 18
- Port: `8080` inside the container, `8082` on the host
- Database: `products` (seeded with sample products by Liquibase)

## Endpoints

| Method | Path | Auth | Purpose |
|--------|------|------|---------|
| GET | `/api/products` | no | List products |
| GET | `/api/products/{id}` | no | Product details |
| POST | `/api/products` | Bearer | Create a product |
| GET | `/actuator/health` | no | Health check |

## Run with Docker

From the project root (see `.env.example` for overrides):

```bash
docker compose up --build product-db product-service user-db user-service
```

`product-service` needs `user-service` running to accept Bearer tokens.

## Run locally without Docker

1. Start PostgreSQL with database `products`, user `products`, password `products` on port `5434`.
2. Start `user-service` on port `8091` (or set `USER_SERVICE_URL`).
3. Run the service:

```bash
./mvnw spring-boot:run
```

## Example

```bash
curl http://localhost:8082/api/products
```
