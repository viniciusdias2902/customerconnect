# customerconnect

REST API in Spring Boot for managing customers, backed by MariaDB running in Docker.

## Stack

- Java 25
- Spring Boot 4.0.5 (Web MVC, Data JPA)
- MariaDB 11
- Maven

## Running

Start the database:

```bash
docker compose -f docker/docker-compose.yml up -d
```

Run the application:

```bash
./mvnw spring-boot:run
```

The API listens on `http://localhost:8080`. The schema is created and updated automatically by Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

## Features

CRUD over a single `Customer` resource.

| Method | Path | Description |
|--------|------|-------------|
| POST | `/customers` | Create a customer |
| GET | `/customers` | List customers with pagination and filters |
| GET | `/customers/{id}` | Get a customer by id |
| PUT | `/customers/{id}` | Update a customer (partial: empty fields are ignored) |
| DELETE | `/customers/{id}` | Delete a customer |

Query parameters on `GET /customers`:

- `page` (default `0`)
- `pageSize` (default `10`)
- `direction` — `asc` or `desc`, applied to `registerDate` (default `asc`)
- `cpf` — optional filter
- `email` — optional filter

A `Customer` has: `id`, `name`, `email` (unique), `cpf` (unique), `phoneNumber`, `registerDate`, `updatedDate`.

## Bruno collection

The `bruno/` folder holds a Bruno collection with one request per endpoint and a `local` environment pointing to `http://localhost:8080`. Open the folder in [Bruno](https://www.usebruno.com/) to use it.

![Bruno HTTP Collection](docs/bruno-collection.png)

## Seed script

`scripts/seed-customers.sh` posts 50 test customers to the API. The payloads are deterministic by index (unique `email`/`cpf`), so re-running against existing data will fail on the unique constraints — truncate the `customer` table first.

```bash
./scripts/seed-customers.sh
COUNT=100 ./scripts/seed-customers.sh
BASE_URL=http://localhost:9090 ./scripts/seed-customers.sh
```
