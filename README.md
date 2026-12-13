# Store API
Spring Boot 4 / Java 21 / PostgreSQL / Spring Data JPA / Lombok.

Create database `store`, execute `src/main/resources/schema.sql`, then run `./mvnw spring-boot:run` or `mvn spring-boot:run`. Configure `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` as needed. Hibernate uses `ddl-auto=validate`.

Swagger: http://localhost:8080/swagger-ui/index.html

CRUD: `/api/categories`, `/api/suppliers`, `/api/products`. Related products: `GET /api/categories/{id}/products`, `GET /api/suppliers/{id}/products`. Stock: `POST /api/products/{id}/sell` and `/restock`, body `{"quantity":2}`.

Product body: `{"name":"Keyboard","price":2500,"stock":12,"categoryId":1,"supplierId":1}`.

Rules: unique names (409); sell cannot exceed stock (409); price changes limited to 50% per update (409); referenced category/supplier cannot be deleted (409); invalid request fields (400); missing ids (404). Category response contains productCount and inventoryValue. POST=201, DELETE=204. See `requests/store.http` for examples. No automated tests are included; test manually with Postman.