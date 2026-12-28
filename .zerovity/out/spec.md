# ZF-5 Create Endpoint to Submit Personal Details
Status: Draft

## 1. Problem and outcome
Users need a public REST operation for submitting personal details, and the application needs to validate and store those details in a development database. This work adds `POST /api/v1/personal-details`, persists valid submissions to H2, and exposes the operation through Swagger UI. Completion is observable by 201 responses containing a generated id, 400 responses for invalid input, persisted records visible in H2, and passing unit and integration tests.

## 2. Scope
**In scope**
- Java 21 and Spring Boot REST API implementation using Maven.
- One unauthenticated `POST /api/v1/personal-details` operation accepting JSON.
- Jakarta validation, H2/JPA persistence, Springdoc Swagger, layered classes, and global error responses.
- Controller, service, repository, and end-to-end integration tests.

**Out of scope**
- GET, PUT, and DELETE operations.
- Authentication, authorization, JWT, OAuth2, API keys, login, and role checks.
- Pagination, search, external databases, frontend code, Docker, retention/export/deletion workflows.

## 3. Requirements
- **R1:** The application must expose `POST /api/v1/personal-details` with `Content-Type: application/json` and accept exactly these request fields: `firstName`, `lastName`, `dateOfBirth`, `address`, and `pinCode`.
- **R2:** The API must reject missing or blank `firstName`, missing or blank `lastName`, missing or blank `address`, a missing or future `dateOfBirth`, and a `pinCode` that is not exactly six ASCII digits.
- **R3:** A valid submission must be converted into a persistent entity and stored in the `personal_details` table, with the database generating the `id`.
- **R4:** A successful submission must return HTTP `201 Created` and a body containing `id`, `firstName`, `lastName`, `dateOfBirth`, `address`, `pinCode`, and the exact message `Personal details saved successfully`.
- **R5:** An invalid JSON request or a validation failure must return HTTP `400 Bad Request` using a global exception handler.
- **R6:** An unexpected persistence failure must return HTTP `500 Internal Server Error` without exposing an exception stack trace or sensitive request data in the response.
- **R7:** The application must use an embedded H2 database named `personaldb`, expose the H2 console at `/h2-console`, and create the `personal_details` table automatically at startup.
- **R8:** Swagger UI must expose and document the POST operation at `/swagger-ui/index.html`, with the OpenAPI document at `/v3/api-docs`, and permit unauthenticated Try it out execution.
- **R9:** The implementation must use the specified Spring Boot layered architecture and Java 21/Maven dependencies.
- **R10:** The implementation must have controller, service, repository, and Spring Boot/H2 integration tests, and Maven build/test commands must pass.

## 4. Acceptance criteria
- **AC1 (R1):** **Given** an HTTP client sends `{ "firstName":"Sharad", "lastName":"Yadav", "dateOfBirth":"1990-05-15", "address":"Gandhinagar, Gujarat", "pinCode":"382010" }` to `POST /api/v1/personal-details`, **When** the request is executed as `application/json`, **Then** the integration test receives HTTP 201 and the response request fields match the submitted values. Verified by `PersonalDetailsIntegrationTest`.
- **AC2 (R1):** **Given** a request has an unsupported content type or no JSON body, **When** it is sent to the endpoint, **Then** the controller test receives HTTP 400. Verified by `PersonalDetailsControllerTest`.
- **AC3 (R2):** **Given** `firstName`, `lastName`, or `address` is missing or blank, **When** a POST is submitted, **Then** HTTP 400 is returned and the response `errors` object identifies the corresponding field with `First name is required`, `Last name is required`, or `Address is required`. Verified by `PersonalDetailsControllerTest`.
- **AC4 (R2):** **Given** `dateOfBirth` is tomorrow or contains an invalid calendar value, **When** a POST is submitted, **Then** HTTP 400 is returned and the `errors` object identifies `dateOfBirth`; tomorrow is rejected as a future date and `2026-02-29` is rejected as invalid JSON/date input. Verified by `PersonalDetailsControllerTest` or integration test.
- **AC5 (R2):** **Given** `pinCode` is `38201` or `3820101`, **When** a POST is submitted, **Then** HTTP 400 is returned and `pinCode` is identified as `PIN code must contain exactly 6 digits`; `382010` is accepted. Verified by `PersonalDetailsControllerTest`.
- **AC6 (R2):** **Given** `pinCode` contains letters or whitespace, **When** a POST is submitted, **Then** HTTP 400 is returned and `pinCode` fails exactly the six-digit rule. Verified by `PersonalDetailsControllerTest`.
- **AC7 (R3):** **Given** valid personal details, **When** the service calls `PersonalDetailsRepository.save(...)`, **Then** the repository receives an entity with all five mapped values and the generated entity id is retained by the result. Verified by `PersonalDetailsServiceImplTest`.
- **AC8 (R3):** **Given** the valid request is submitted through the running application, **When** the integration test queries H2 by the returned id, **Then** all five submitted values and the generated id match the response. Verified by `PersonalDetailsIntegrationTest`.
- **AC9 (R4):** **Given** a valid submission, **When** persistence succeeds, **Then** the exact response status is 201 and the body contains a positive database-generated `id`, the submitted fields, and message `Personal details saved successfully`. Verified by `PersonalDetailsControllerTest` and `PersonalDetailsIntegrationTest`.
- **AC10 (R5):** **Given** malformed JSON such as `{"firstName":`, **When** it is posted, **Then** HTTP 400 is returned with `status: 400` and `message: "Validation failed"` or the project-defined invalid-request message; no full exception stack trace is returned. Verified by `PersonalDetailsControllerTest`.
- **AC11 (R5):** **Given** more than one field violates validation, **When** a POST is submitted, **Then** HTTP 400 is returned and `errors` contains one entry per violated field. Verified by `PersonalDetailsControllerTest`.
- **AC12 (R6):** **Given** the repository throws an unexpected persistence exception, **When** the service is called, **Then** the global handler returns HTTP 500 and no exception message, stack trace, or personal-data field value is exposed. Verified by `PersonalDetailsServiceImplTest` and `PersonalDetailsControllerTest`.
- **AC13 (R7):** **Given** the application starts with the H2 configuration, **When** `SELECT * FROM personal_details` is executed against `/h2-console`, **Then** the `personal_details` table exists and an integration-test submission appears with all mapped fields. Verified by `PersonalDetailsIntegrationTest`; manual H2 console check is optional.
- **AC14 (R8):** **Given** the application is running without credentials, **When** a browser opens `/swagger-ui/index.html`, **Then** the UI loads the `POST /api/v1/personal-details` operation, its request/response schemas, and success/error status codes. Verified by manual step; `/v3/api-docs` must also return the operation without authentication.
- **AC15 (R9):** **Given** the Maven project is inspected and built with Java 21, **When** `mvn test` and `mvn package` run, **Then** the build includes web, JPA, validation, H2, Springdoc, and test dependencies and completes successfully. Verified by Maven build logs.
- **AC16 (R10):** **Given** the repository test suite is run, **When** `mvn test` completes, **Then** all controller, service, `@DataJpaTest` repository, context-load, and H2-backed integration tests pass. Verified by Maven.

## 5. Technical design
The existing `HelloWorldApplication` Spring Boot entry point will become the application entry point for the REST API, in the `com.example.personaldetails` package or an equivalent package that is consistently scanned. The Maven artifact may remain `hello-world` or be renamed consistently in `pom.xml`; no external API consumers are identified.

### Components
- `pom.xml`: add `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`, `h2`, and `springdoc-openapi-starter-webmvc-ui`, while retaining `spring-boot-starter-test`.
- `src/main/resources/application.yml`: configure H2 URL `jdbc:h2:mem:personaldb`, H2 console, JPA DDL `create-drop`, and SQL display settings.
- `src/main/java/com/example/personaldetails/model/PersonalDetails.java`: POJO used only as request data; no JPA annotations.
- `src/main/java/com/example/personaldetails/entity/PersonalDetailsEntity.java`: JPA entity mapped to `personal_details`, identity-generated `id`, and all five fields.
- `src/main/java/com/example/personaldetails/repository/PersonalDetailsRepository.java`: extends `JpaRepository<PersonalDetailsEntity, Long>`.
- `src/main/java/com/example/personaldetails/service/PersonalDetailsService.java` and `PersonalDetailsServiceImpl.java`: validate already-validated POJO input, map model to entity, call `save`, and map the saved entity to a response.
- `src/main/java/com/example/personaldetails/controller/PersonalDetailsController.java`: accepts `@Valid` JSON and returns `ResponseEntity` with 201.
- `src/main/java/com/example/personaldetails/exception/GlobalExceptionHandler.java`: maps bean-validation and malformed-request exceptions to 400; maps unexpected persistence/server exceptions to 500.
- `src/main/java/com/example/personaldetails/config/OpenApiConfig.java`: defines API metadata and endpoint documentation if custom metadata is needed.

### Interface
- Request: `POST /api/v1/personal-details`, JSON fields `firstName: String`, `lastName: String`, `dateOfBirth: ISO-8601 LocalDate`, `address: String`, `pinCode: String`.
- Success: HTTP 201, generated positive `id`, submitted fields, and exact `message`.
- Validation error: HTTP 400, `{ "status": 400, "message": "Validation failed", "errors": { "<field>": "<field message>" } }`.
- Invalid JSON is represented as HTTP 400 and must not return the raw parser exception.
- Persistence/server error: HTTP 500, generic message only.

### Validation and data behavior
- Jakarta validation requires nonblank names and address, a required past `LocalDate`, and a six-digit PIN.
- `dateOfBirth` must be before the application's current date, not merely not in the future.
- The name, address, and PIN values are persisted without a specified normalization or duplicate/update policy.
- H2 is in-memory and loses records after process shutdown.

### Test design
- `PersonalDetailsControllerTest`: MockMvc validates success, field validation, malformed JSON, empty body, and handler behavior.
- `PersonalDetailsServiceImplTest`: Mockito validates POJO/entity mapping, repository invocation, generated id, response mapping, and persistence failure.
- `PersonalDetailsRepositoryTest`: `@DataJpaTest` verifies save, generated key, retrieval, and all field mappings.
- `PersonalDetailsIntegrationTest`: `@SpringBootTest` plus H2 and a real HTTP request verifies 201 and persisted record data.

## 6. Risks and open points
- **PII exposure:** No authentication is required by the approved ticket, so unauthenticated callers can submit personal data. This is an explicit initial/local-development risk; production access controls and data protection remain out of scope.
- **Error-data leakage:** The sample validation error shape is required, but no repository/logging policy is specified. No raw exception or PII should be returned; operational logging policy is an open implementation decision.
- **Retention and privacy:** No duplicate handling, update behavior, retention period, masking, export, or deletion requirement is specified. Submission is insert-only; no merge or duplicate update behavior is required.
- **Package rename:** The repository currently uses `com.example.helloworld`; the implementation must repackage or consistently scan the personal-details classes. No external package consumer is identified.
- **Date timezone:** A date-only past-date check uses the server's current date; no alternate customer timezone is specified.

## 7. Traceability
| Requirement | Acceptance criteria | Planned check |
|---|---|---|
| R1 | AC1, AC2 | `PersonalDetailsIntegrationTest`; `PersonalDetailsControllerTest` |
| R2 | AC3, AC4, AC5, AC6 | `PersonalDetailsControllerTest` |
| R3 | AC7, AC8 | `PersonalDetailsServiceImplTest`; `PersonalDetailsIntegrationTest` |
| R4 | AC9 | `PersonalDetailsControllerTest`; `PersonalDetailsIntegrationTest` |
| R5 | AC10, AC11 | `PersonalDetailsControllerTest` |
| R6 | AC12 | `PersonalDetailsServiceImplTest`; `PersonalDetailsControllerTest` |
| R7 | AC13 | `PersonalDetailsIntegrationTest`; optional manual H2 console check |
| R8 | AC14 | `/v3/api-docs` HTTP check; manual Swagger UI check |
| R9 | AC15 | `mvn test`; `mvn package` |
| R10 | AC16 | Maven test suite |

## 8. Tasks
- `zf5-api-validation`: Create the web API, request model, validation, global exception handling, Swagger configuration, and Maven web/test dependencies. (paths: `pom.xml`, `src/main/java/com/example/personaldetails/controller/`, `src/main/java/com/example/personaldetails/model/`, `src/main/java/com/example/personaldetails/exception/`, `src/main/java/com/example/personaldetails/config/`, `src/test/java/com/example/personaldetails/controller/`)
- `zf5-persistence`: Create the JPA entity, repository, service interface/implementation, H2 configuration, and persistence unit tests. (paths: `src/main/resources/application.yml`, `src/main/java/com/example/personaldetails/entity/`, `src/main/java/com/example/personaldetails/repository/`, `src/main/java/com/example/personaldetails/service/`, `src/test/java/com/example/personaldetails/service/`, `src/test/java/com/example/personaldetails/repository/`)
- `zf5-integration-entrypoint`: Convert the existing application entry point to the personal-details application package and add H2-backed end-to-end integration tests. (paths: `src/main/java/com/example/personaldetails/PersonalDetailsApplication.java`, `src/main/java/com/example/helloworld/`, `src/test/java/com/example/personaldetails/`, `README.md`)
