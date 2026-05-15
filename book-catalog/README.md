# Book Catalog

A Spring Boot REST API for managing a book catalog.
Demo project for Programming Environments (EPAM x NYE), 2023–24 style.

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 (in-memory, default) / MySQL (Docker, grade 4–5)
- REST API (JSON)
- JaCoCo (code coverage)
- Checkstyle (Google style)
- GitHub Actions (CI)
- Docker + Docker Compose

## Database Tables

| Table     | Description                    |
|-----------|-------------------------------|
| `authors` | Author name, nationality, birth year |
| `genres`  | Genre name and description     |
| `books`   | Title, ISBN, year, page count — linked to Author and Genre |

## Running Locally (H2)

```bash
mvn spring-boot:run
```

API available at `http://localhost:8080`
H2 console at `http://localhost:8080/h2-console`

## Running with Docker (MySQL)

```bash
# Build the jar first
mvn clean package -DskipTests

# Start MySQL + app
docker-compose up --build
```

## API Endpoints

### Books
| Method | Path              | Description      |
|--------|-------------------|-----------------|
| GET    | /api/books        | List all books  |
| GET    | /api/books/{id}   | Get book by ID  |
| POST   | /api/books        | Create book     |
| PUT    | /api/books/{id}   | Update book     |
| DELETE | /api/books/{id}   | Delete book     |

### Authors
| Method | Path               | Description       |
|--------|--------------------|------------------|
| GET    | /api/authors       | List all authors |
| GET    | /api/authors/{id}  | Get author by ID |
| POST   | /api/authors       | Create author    |
| PUT    | /api/authors/{id}  | Update author    |
| DELETE | /api/authors/{id}  | Delete author    |

### Genres
| Method | Path              | Description      |
|--------|-------------------|-----------------|
| GET    | /api/genres       | List all genres |
| GET    | /api/genres/{id}  | Get genre by ID |
| POST   | /api/genres       | Create genre    |
| PUT    | /api/genres/{id}  | Update genre    |
| DELETE | /api/genres/{id}  | Delete genre    |

## Example Request

```json
POST /api/books
{
  "title": "Dune",
  "isbn": "978-0441013593",
  "publishYear": 1965,
  "pageCount": 412,
  "description": "An epic science fiction novel.",
  "authorId": 1,
  "genreId": 3
}
```

## Running Tests

```bash
mvn test
```

JaCoCo report generated at `target/site/jacoco/index.html`

## Checkstyle

```bash
mvn checkstyle:check
```
