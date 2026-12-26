# ZF-4 Implement a Spring Boot REST Endpoint

Status: Draft

## 1. Problem and outcome

Zerovity needs a minimal Spring Boot HTTP endpoint that can be called through a standard HTTP client. The endpoint will confirm the application is running and returning a JSON response. Success is demonstrated by a successful HTTP 200 response containing the documented JSON payload.

## 2. Scope

**In scope**
- Add Spring MVC support to the existing Maven application.
- Add a REST controller for `GET /api/hello`.
- Return a JSON greeting from the endpoint.
- Add an automated JUnit test for the successful endpoint response.

**Out of scope**
- Authentication, authorization, rate limiting, persistence, and external service calls.
- Additional endpoints or application configuration beyond what Spring Boot supplies.
- Client application or Postman collection.

## 3. Requirements

- **R1:** The application must expose a controller class annotated with `@RestController`.
- **R2:** The controller must handle `GET /api/hello` and return HTTP status `200 OK`.
- **R3:** A successful `/api/hello` response must use `application/json` and return `{"message":"Hello, World!"}`.
- **R4:** The endpoint must be callable by an HTTP client when the Spring Boot application is running on its default port `8080`.
- **R5:** The application must include a JUnit test that verifies the successful endpoint response.

## 4. Acceptance criteria

- **AC1 (R1):** Integration test: when the Spring application context starts, the controller is discovered and `HelloController` is a Spring bean whose class is annotated with `@RestController`.
- **AC2 (R1, R2):** Integration test: given the application is running, a `GET` request to `/api/hello` reaches the controller and returns status `200`.
- **AC3 (R2):** Integration test: given the application is running, a request to `/api/hello` using an unsupported HTTP method, such as `POST`, is not treated as a successful `GET` response. It must return a status other than `200`.
- **AC4 (R3):** Integration test: given the application is running, `GET /api/hello` must include `Content-Type: application/json` and the exact JSON body `{"message":"Hello, World!"}`.
- **AC5 (R4):** Manual: start the application, send `GET http://localhost:8080/api/hello` with Postman or another HTTP client, and verify status `200`, JSON content type, and body `{"message":"Hello, World!"}`.
- **AC6 (R5):** Unit/integration test: run `mvn test`; `HelloWorldApplicationTests` or a dedicated `HelloControllerTest` JUnit test must pass and must assert status `200`, JSON content type, and body `{"message":"Hello, World!"}`.

## 5. Technical design

The existing Maven project uses Spring Boot `3.3.4` and Java `21`. Add `spring-boot-starter-web` to `pom.xml` so Spring MVC and an embedded server are available.

Add `src/main/java/com/example/helloworld/HelloController.java`. The class must be annotated with `@RestController`, and its method must be mapped with `@GetMapping("/api/hello")`. The method must serialize a JSON object with a `message` property set to `Hello, World!`. No data-layer or configuration changes are required.

Add or update JUnit coverage under `src/test/java/com/example/helloworld/`, preferably using `MockMvc` in `@SpringBootTest` or `@WebMvcTest` mode. The test must verify status, content type, and exact response body. Spring Boot will use port `8080` for the manual HTTP client check unless the environment overrides server configuration.

No custom failure handling is specified. No endpoint-specific exceptions are expected.

## 6. Risks and open points

- **R1:** Spring MVC dependency installation and bean discovery may require the application to include the web starter.
- **R2:** No response payload was specified in the request. This spec uses `{"message":"Hello, World!"}` because it preserves the existing `Hello, World!` application greeting.
- **R1-R5:** The host and port outside local manual testing are deployment-dependent; `8080` is the Spring Boot default.

## 7. Traceability

| Requirement | Acceptance criteria | Planned check |
|---|---|---|
| R1 | AC1, AC2 | Integration test and source review |
| R2 | AC2, AC3 | MockMvc integration test |
| R3 | AC4, AC5, AC6 | MockMvc test and manual HTTP client test |
| R4 | AC5 | Manual test with Postman or another HTTP client |
| R5 | AC6 | JUnit test run through `mvn test` |

## 8. Tasks

- `ZF-4-T1`: Add Spring MVC dependency and implement `HelloController` (`pom.xml`, `src/main/java/com/example/helloworld/HelloController.java`)
- `ZF-4-T2`: Add JUnit endpoint coverage (`src/test/java/com/example/helloworld/`)
