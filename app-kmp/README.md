# app-kmp

Shared application core for App Template.

This module contains the product-facing UI and application logic that Android and iOS both use. If a feature is not inherently platform-specific, it should usually live here first.

## Responsibilities

- Compose Multiplatform UI
- MVVM-based reactive view models and state flows
- Repositories and networking
- Platform abstractions with `expect` / `actual`
- Integration with shared DTOs and validators from `:shared`
- Responsive UI behavior across Android and iOS form factors
- Shared hooks for Firebase-driven features such as push and messaging

## Tech Stack

| Area | Choice |
| --- | --- |
| Language | Kotlin `2.3.20` |
| Multiplatform | Kotlin Multiplatform |
| UI | Compose Multiplatform `1.10.3` |
| Architecture | MVVM-based reactive UI flow |
| Networking | Ktor Client `3.4.2` |
| Concurrency | Kotlin Coroutines `1.10.2` |
| UI strategy | Responsive layouts for phone and tablet compatibility |
| Firebase touchpoints | Push, messaging, and mobile engagement integration points |
| Android target | Android KMP library plugin `9.0.0-alpha06`, SDK `36`, min SDK `24` |
| iOS output | Static framework named `AppKmp` |

## Module Boundaries

### What belongs here

- Shared screens and design system code
- Shared app state and MVVM view models
- Network repositories
- Platform adapters exposed through `expect` / `actual`
- Feature logic that should behave the same on Android and iOS
- Responsive layout decisions that should stay consistent across mobile platforms

### What should stay out

- Android launcher metadata and app icons
- Android-specific packaging and signing
- iOS project settings and signing
- Pure DTO and validation contracts that backend also uses

Those belong in `androidApp`, `iosApp`, and `shared`.

## Source Layout

```text
app-kmp/
├── src/commonMain/
│   ├── TemplateApp.kt
│   ├── network/
│   ├── platform/
│   └── user/
├── src/androidMain/
├── src/iosMain/
└── src/jvmMain/
```

## Key Files

- `src/commonMain/kotlin/com/example/app/appkmp/TemplateApp.kt`
  The root Compose entry point used by both wrappers.
- `src/commonMain/kotlin/com/example/app/appkmp/user/UserRepository.kt`
  Loads `UserDTO` from the backend and validates it with the shared rules.
- `src/commonMain/kotlin/com/example/app/appkmp/user/UserViewModel.kt`
  Coordinates async loading and MVVM-driven UI state.
- `src/iosMain/kotlin/com/example/app/appkmp/MainViewController.kt`
  Exposes the shared Compose UI as a UIKit view controller.

## Dependency Graph

```text
androidApp --> app-kmp --> shared
iosApp     --> app-kmp --> shared
```

## Preview Notes

- The module keeps `@Preview` functions so Android Studio can render Android-facing previews where supported.
- IntelliJ IDEA should not be treated as the primary preview surface for this KMP Android setup.
- Use Android Studio previews, the Android emulator, or a physical device for reliable UI verification.

## Typical Workflow

1. Add or update the payload shape in `:shared`.
2. Read the shared type directly from `app-kmp`.
3. Implement the screen, view model, and repository in `commonMain`.
4. Add `androidMain` or `iosMain` code only when a platform truly needs its own behavior.
5. Keep Firebase entry wiring thin and platform-aware while leaving feature consumption in shared code.

## Commands

```bash
./gradlew :app-kmp:compileKotlinIosSimulatorArm64
./gradlew :androidApp:assembleDebug
```

`app-kmp` is intentionally product-focused. The goal is to spend most feature development time here, not in the wrappers.
