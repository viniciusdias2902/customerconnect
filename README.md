# customerconnect

API REST em Spring Boot para gerenciamento de clientes, com MariaDB rodando em Docker.

## Stack

- Java 25
- Spring Boot 4.0.5 (Web MVC, Data JPA)
- MariaDB 11
- Maven

## Executando

Suba o banco:

```bash
docker compose -f docker/docker-compose.yml up -d
```

Rode a aplicação:

```bash
./mvnw spring-boot:run
```

A API escuta em `http://localhost:8080`. O schema é criado e atualizado automaticamente pelo Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

## Funcionalidades

CRUD sobre um único recurso `Customer`.

| Método | Caminho | Descrição |
|--------|---------|-----------|
| POST | `/customers` | Criar um cliente |
| GET | `/customers` | Listar clientes com paginação e filtros |
| GET | `/customers/{id}` | Buscar um cliente pelo id |
| PUT | `/customers/{id}` | Atualizar um cliente (parcial: campos vazios são ignorados) |
| DELETE | `/customers/{id}` | Remover um cliente |

Parâmetros de query em `GET /customers`:

- `page` (padrão `0`)
- `pageSize` (padrão `10`)
- `direction` — `asc` ou `desc`, aplicado a `registerDate` (padrão `asc`)
- `cpf` — filtro opcional
- `email` — filtro opcional

Um `Customer` tem: `id`, `name`, `email` (único), `cpf` (único), `phoneNumber`, `registerDate`, `updatedDate`.

## Coleção Bruno

A pasta `bruno/` tem uma coleção com uma request por endpoint e um environment `local` apontando para `http://localhost:8080`. Abra a pasta no [Bruno](https://www.usebruno.com/) para usar.

![Coleção HTTP no Bruno](docs/bruno-collection.png)

## Script de seed

O `scripts/seed-customers.sh` envia 50 clientes de teste para a API via POST. Os payloads são determinísticos por índice (`email` e `cpf` únicos), então rodar novamente sobre dados existentes falha nas constraints de unicidade — dê `TRUNCATE` na tabela `customer` antes.

```bash
./scripts/seed-customers.sh
COUNT=100 ./scripts/seed-customers.sh
BASE_URL=http://localhost:9090 ./scripts/seed-customers.sh
```

## Uso de IA

O Claude foi usado para:

- gerar o script `scripts/seed-customers.sh` que popula o banco com dados de teste
- auxiliar na redação deste README
