# shared

Shared contracts module for App Template.

This module is the bridge between the backend and the app. It should remain small, explicit, and stable. If both the server and the client need to agree on a type or validation rule, it belongs here.

## Responsibilities

- DTOs shared by backend and app
- Validation logic for shared payloads
- Serialization-ready models
- Cross-layer contract code that should compile on every target

## Tech Stack

| Area | Choice |
| --- | --- |
| Language | Kotlin `2.3.20` |
| Multiplatform | Kotlin Multiplatform |
| Serialization | Kotlinx Serialization `1.11.0` |
| Validation | Konform `0.11.1` |
| Android target | Android KMP library plugin `9.0.0-alpha06`, SDK `36`, min SDK `24` |
| JVM target | Java `17` bytecode for shared JVM consumers |

## Design Rules

- Keep this module free from UI code.
- Keep this module free from HTTP clients and repository logic.
- Prefer data classes, validators, and small pure functions.
- Treat breaking changes here as contract changes for both backend and app.

## Current Contents

```text
shared/
├── src/commonMain/kotlin/com/example/app/shared/user/UserDTO.kt
└── src/commonTest/kotlin/com/example/app/shared/user/UserDTOTest.kt
```

### `UserDTO`

The sample `UserDTO` demonstrates the intended pattern:

- one serializable DTO
- one shared validator
- one validation helper (`validationMessages()`)

That lets the backend reject invalid payloads and the app validate the same payload with the same rules.

## Used By

- `:backend`
- `:app-kmp`

## Commands

```bash
./gradlew :shared:jvmTest
```

## What To Add Next

- Request and response DTOs
- Domain-level validation helpers
- Shared enums and value objects

If code feels product-specific, UI-specific, or transport-specific, it probably belongs outside `shared`.
