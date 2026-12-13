# Store API

Spring Boot 4 / Java 21 / PostgreSQL / Spring Data JPA / Lombok.

## Requirements

- Java 21
- Maven
- Docker Desktop (or Docker Engine) with the Docker Compose plugin

## Run PostgreSQL with Docker

The repository includes a Docker Compose service for PostgreSQL. The database schema and sample data are initialized automatically on the first run.

```bash
docker compose up -d
```

Check the database container:

```bash
docker compose ps
docker compose logs -f db
```

PostgreSQL is exposed on `localhost:5432` with these default credentials:

| Setting | Default |
| --- | --- |
| Database | `store` |
| Username | `postgres` |
| Password | `postgres` |
| Port | `5432` |

You can override these values by creating a `.env` file in the project root. For example:

```env
POSTGRES_DB=store
POSTGRES_USER=postgres
POSTGRES_PASSWORD=change-me
POSTGRES_PORT=5432
```

If you change the username, password, or database name, set the matching `DB_USERNAME`, `DB_PASSWORD`, and `DB_URL` environment variables when running the Spring application.

## Run the Spring Boot application

Run the API locally while PostgreSQL is running in Docker:

```bash
mvn spring-boot:run
```

The default Spring datasource points to `jdbc:postgresql://localhost:5432/store`.

Swagger UI: http://localhost:8080/swagger-ui/index.html

## Database commands

Stop the database container without deleting its data:

```bash
docker compose down
```

Start it again:

```bash
docker compose up -d
```

To delete the database volume and all stored data (including the sample data), run:

```bash
docker compose down -v
```

The `schema.sql` initialization script runs only when PostgreSQL creates an empty data directory. If the volume already exists, changing `schema.sql` will not re-run it automatically.

## API endpoints

CRUD: `/api/categories`, `/api/suppliers`, `/api/products`.

Related products:
- `GET /api/categories/{id}/products`
- `GET /api/suppliers/{id}/products`

Stock operations:
- `POST /api/products/{id}/sell`
- `POST /api/products/{id}/restock`

Both stock endpoints accept a body such as:

```json
{
  "quantity": 2
}
```

Example product body:

```json
{
  "name": "Keyboard",
  "price": 2500,
  "stock": 12,
  "categoryId": 1,
  "supplierId": 1
}
```

## Business rules

- Names must be unique (409).
- Selling cannot exceed available stock (409).
- Price changes are limited to 50% per update (409).
- A category or supplier referenced by products cannot be deleted (409).
- Invalid request fields return 400.
- Missing IDs return 404.
- Category responses include `productCount` and `inventoryValue`.
- Create operations return 201; delete operations return 204.

See `requests/store.http` for request examples. No automated tests are included; test manually with Postman.
