# Personal Details Submission API

A Spring Boot REST API that validates and persists personal details in H2.

## Requirements

- Java 21 or newer
- Maven 3.6.3 or newer

## Run

From this directory, run:

```sh
mvn spring-boot:run
```

POST personal details to `http://localhost:8080/api/v1/personal-details`.

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI: `http://localhost:8080/v3/api-docs`
- H2 console: `http://localhost:8080/h2-console`

Run the tests with `mvn test` and build with `mvn package`.