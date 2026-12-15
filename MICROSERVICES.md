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

Local learning scaffold: separate in-memory H2 databases reset on restart. Loopback binding prevents direct remote access. No authentication, cross-service validation, inventory reservation, payment processing, or gateway yet. Orders and payments start PENDING; payment endpoint only records a request, never charges money. Do not deploy publicly. Next steps: MySQL per service, migrations, REST clients, authentication, inventory consistency, idempotency and payment provider sandbox.
