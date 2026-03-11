# Demo Spring Boot Application

This project exposes two REST endpoints under `/api/items`:

* `GET /api/items` - returns a list of `Item` objects.
* `GET /api/items/{id}` - returns a single `Item` by its `id`.

The application uses a simple in-memory list and no HTML templates.

## Run

```bash
mvn spring-boot:run
```

