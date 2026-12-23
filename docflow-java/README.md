# DocFlow: Java Document Intake API

DocFlow is a small portfolio project that demonstrates a document-intake workflow using Java, Spring Boot, REST APIs, SQL persistence, automated tests, Docker, and GitHub Actions. It is an independent demo built with fictional records; it is not employer or client software and contains no production data.

## What it does

- Accepts a document intake request and validates required fields.
- Stores records in PostgreSQL through Spring Data JPA.
- Provides endpoints to create, list, retrieve, and update a document's workflow status.
- Returns clear API errors for invalid requests and missing records.
- Includes unit tests and a CI workflow that builds and tests the application.
- Runs locally with Docker Compose.

## Technology

Java 21, Spring Boot 3.5, Spring Web, Bean Validation, Spring Data JPA, PostgreSQL, JUnit 5, Mockito, Maven, Docker, GitHub Actions.

## Run locally

Requirements: Java 21 and Docker with Docker Compose.

```bash
docker compose up --build
```

The API listens on `http://localhost:8080`. To run the tests locally with Maven:

```bash
mvn test
```

## API examples

Create an intake record:

```bash
curl -X POST http://localhost:8080/api/documents \
  -H 'Content-Type: application/json' \
  -d '{"fileName":"claim-1042.pdf","documentType":"CLAIM","submittedBy":"demo.user@example.com"}'
```

List records:

```bash
curl 'http://localhost:8080/api/documents?page=0&size=20'
```

Get one record or update its status:

```bash
curl http://localhost:8080/api/documents/1

curl -X PATCH http://localhost:8080/api/documents/1/status \
  -H 'Content-Type: application/json' \
  -d '{"status":"PROCESSING"}'
```

Valid statuses are `RECEIVED`, `PROCESSING`, `APPROVED`, `NEEDS_REVIEW`, and `REJECTED`.

## Design notes

The controller handles HTTP concerns, the service owns workflow operations, and the repository handles persistence. Request DTO validation keeps malformed input out of the service layer. The API returns a paginated list so callers do not need to load every record at once. Configuration is externalized through environment variables for local and CI use.

## Resume and interview connection

This demo gives me a concrete way to discuss Java and object-oriented design, REST API development, SQL-backed persistence, request validation, exception handling, automated testing, containerization, and CI. It is a learning/portfolio implementation and does not claim to reproduce any employer's system.
