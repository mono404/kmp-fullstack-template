# backend

Spring Boot backend for App Template.

This module serves the API layer and business logic for the product while reusing the same DTO and validation rules that the app consumes from `:shared`. The design goal is simple: keep the server explicit enough that both humans and AI agents can move through it without guessing.

## Responsibilities

- HTTP API endpoints
- Backend business logic
- PostgreSQL persistence with Exposed
- Stateless authentication with Spring Security + JWT
- OpenAPI 3 documentation with SpringDoc
- Integration with shared DTOs and validators from `:shared`

## Tech Stack

| Area             | Choice                             |
|------------------|------------------------------------|
| Framework        | Spring Boot `4.0.6`                |
| Language         | Kotlin `2.3.20`                    |
| Runtime          | Java `25`                          |
| Web stack        | Spring MVC                         |
| Database         | PostgreSQL + Exposed               |
| Security         | Spring Security + JWT              |
| API docs         | SpringDoc (OpenAPI 3)              |
| Configuration    | `application.yml`                  |
| Concurrency      | Kotlin Coroutines, virtual threads |
| Shared contracts | Direct dependency on `:shared`     |

## Dependency Boundary

```text
backend --> shared
```

The backend owns API behavior, persistence, and authorization, but it does not redefine payload shapes that already live in `:shared`.

## Entry Points

- `src/main/kotlin/com/example/app/backend/TemplateBackendApplication.kt`
  Spring Boot application bootstrap.
- `src/main/kotlin/com/example/app/backend/api/UserController.kt`
  Sample controller returning a shared `UserDTO`.
- `src/main/kotlin/com/example/app/backend/config/DatabaseConfig.kt`
  Exposed-to-`DataSource` bridge for PostgreSQL-backed persistence.
- `src/main/kotlin/com/example/app/backend/config/OpenApiConfig.kt`
  OpenAPI metadata and JWT bearer scheme registration.
- `src/main/kotlin/com/example/app/backend/security/SecurityConfig.kt`
  Stateless Spring Security setup with JWT-oriented defaults.
- `src/main/resources/application.yml`
  Runtime defaults, datasource placeholders, and SpringDoc paths.

## Sample Endpoint

```http
GET /api/users/sample
```

Example response:

```json
{
  "id": "user-001",
  "displayName": "App Template",
  "email": "hello@example.com",
  "bio": "shared 모듈의 UserDTO를 Spring MVC와 Compose UI가 함께 사용합니다.",
  "level": 7
}
```

The controller validates this payload with the shared validator before returning it.

## Configuration Notes

- PostgreSQL connection values are read from `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`, with local defaults in `application.yml`.
- JWT defaults live under `kmp-fullstack-template.security.jwt`.
- Swagger UI is exposed at `/swagger-ui.html` and the OpenAPI spec at `/v3/api-docs`.
- The sample endpoint remains open so the KMP client can bootstrap against a simple shared-contract example.

## Commands

```bash
./gradlew :backend:bootRun
./gradlew :backend:test
```

## Notes

- The sample server listens on port `8080`.
- The app-side repository currently reads `http://localhost:8080/api/users/sample`.
- Persistence, auth, and docs are wired with lightweight defaults so the module can grow without changing the shared contract pattern.
