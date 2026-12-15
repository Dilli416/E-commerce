# E-commerce microservices
Four standalone Maven applications, Java 21 and Spring Boot 4.1.0 (matching the original initializer). Original application is preserved.

Run from the repository root in four terminals (Maven installed):

- `mvn -f user-service/pom.xml spring-boot:run` — 8081
- `mvn -f product-service/pom.xml spring-boot:run` — 8082
- `mvn -f order-service/pom.xml spring-boot:run` — 8083
- `mvn -f payment-service/pom.xml spring-boot:run` — 8084

Run tests with `mvn -f user-service/pom.xml test` (repeat for each service).

Each service provides POST, GET list and GET by ID at its base URL:

| URL | Example POST JSON |
|---|---|
| http://localhost:8081/api/users | `{"name":"Demo","email":"demo@example.com"}` |
| http://localhost:8082/api/products | `{"name":"Keyboard","price":999.00,"stock":10}` |
| http://localhost:8083/api/orders | `{"userId":1,"productId":1,"quantity":2}` |
| http://localhost:8084/api/payments | `{"orderId":1,"amount":1998.00}` |

Local learning scaffold: separate persistent MySQL databases. H2 is used only for tests. Loopback binding prevents direct remote access. No authentication, cross-service validation, inventory reservation, payment processing, or gateway yet. Orders and payments start PENDING; payment endpoint only records a request, never charges money. Do not deploy publicly. Next steps: migrations, REST clients, authentication, inventory consistency, idempotency and payment provider sandbox.

## MySQL setup
Run `database/create-databases.sql` in MySQL Workbench as an administrator. Create a separate local account for each service (replace the example password before executing):

```sql
CREATE USER 'user_app'@'localhost' IDENTIFIED BY 'REPLACE_WITH_UNIQUE_PASSWORD';
GRANT ALL PRIVILEGES ON user_db.* TO 'user_app'@'localhost';
CREATE USER 'product_app'@'localhost' IDENTIFIED BY 'REPLACE_WITH_UNIQUE_PASSWORD';
GRANT ALL PRIVILEGES ON product_db.* TO 'product_app'@'localhost';
CREATE USER 'order_app'@'localhost' IDENTIFIED BY 'REPLACE_WITH_UNIQUE_PASSWORD';
GRANT ALL PRIVILEGES ON order_db.* TO 'order_app'@'localhost';
CREATE USER 'payment_app'@'localhost' IDENTIFIED BY 'REPLACE_WITH_UNIQUE_PASSWORD';
GRANT ALL PRIVILEGES ON payment_db.* TO 'payment_app'@'localhost';
```

Set `DB_PASSWORD` to the corresponding account password in each IntelliJ run configuration. `DB_USERNAME` defaults to the matching service account; `DB_HOST` defaults to localhost and `DB_PORT` to 3306. Do not commit passwords. Hibernate update is for development only; use migrations in production. The original root application is not used.
