# AGENT.md

Operating guide for AI agents working in the **kmp-fullstack-template** repository.

This file is the single source of truth for autonomous and assisted contributions. Read it before any non-trivial change. For deep context on a specific module, follow the linked README.

---

## 1. Project Vision

> **TEMPLATE NOTE:** Replace this section with your product's purpose, target users, and any non-obvious constraints. Keep it short — the rest of this file is the operating manual; this is the *why*.

- **Purpose:** _Describe what the product does and who it serves._
- **Philosophy:** **Vibe Coding (AI-driven Development).** All code must be easy for AI to understand, with clear boundaries between modules.
- **Core Strategy:** Treat `:shared` as the **Single Source of Truth** to keep server and client types synchronized.

`kmp-fullstack-template` is a Kotlin-first monorepo that delivers the product across:

- a Spring Boot backend
- a Kotlin Multiplatform shared core
- Android and iOS thin wrappers
- a Next.js admin dashboard
- a Next.js service / marketing web surface (web-to-app, Google exposure, AEO)
- Terraform-managed infrastructure

The guiding rule is fixed:

> Define shared contracts once, build product logic once, and wrap each platform as thinly as possible.

Agents must respect this rule. Do not duplicate DTOs, validators, or business logic across modules.

---

## 2. Module Map

| Module     | Path                         | Role                                        | Stack                                                                   | README                                       |
|------------|------------------------------|---------------------------------------------|-------------------------------------------------------------------------|----------------------------------------------|
| backend    | [`backend/`](backend/)       | Spring Boot API server                      | Spring Boot 4.0.6, Kotlin, Java 25, PostgreSQL, Exposed, JWT, SpringDoc | [backend/README.md](backend/README.md)       |
| shared     | [`shared/`](shared/)         | Cross-platform DTOs and validators          | Kotlin Multiplatform, kotlinx.serialization 1.11.0, Konform 0.11.1      | [shared/README.md](shared/README.md)         |
| app-kmp    | [`app-kmp/`](app-kmp/)       | Shared Compose UI, MVVM, repositories       | Kotlin Multiplatform, Compose Multiplatform 1.10.3, Ktor 3.4.2          | [app-kmp/README.md](app-kmp/README.md)       |
| androidApp | [`androidApp/`](androidApp/) | Android launcher / packaging                | AGP 9.0.0-alpha06, AndroidX Activity Compose 1.13.0                             | [androidApp/README.md](androidApp/README.md) |
| iosApp     | [`iosApp/`](iosApp/)         | Xcode shell embedding `AppKmp` framework    | SwiftUI, Xcode                                                          | [iosApp/README.md](iosApp/README.md)         |
| admin      | [`admin/`](admin/)           | Internal operations dashboard               | Next.js App Router, Tailwind, shadcn/ui, Vercel                         | [admin/README.md](admin/README.md)           |
| web        | [`web/`](web/)               | Marketing & acquisition site                | Next.js App Router, Tailwind, Vercel                                    | [web/README.md](web/README.md)               |
| terraform  | [`terraform/`](terraform/)   | IaC baseline & delivery docs                | Terraform, GitHub Actions                                               | [terraform/README.md](terraform/README.md)   |
| .github    | [`.github/`](.github/)       | Repo automation: PR labels, scope guard, CI | GitHub Actions                                                          | [.github/AUTOMATION.md](.github/AUTOMATION.md)       |

### Gradle inclusion (`settings.gradle.kts`)

Only Kotlin/JVM modules are part of the Gradle build:

```
:app-kmp
:backend
:shared
:androidApp
```

`iosApp`, `admin`, `web`, and `terraform` are **not** Gradle subprojects. Treat them as independent build roots.

---

## 3. Architecture & Dependency Boundaries

```mermaid
flowchart LR
  backend -->|uses shared contracts| shared
  app-kmp -->|uses shared contracts| shared
  androidApp -->|launches| app-kmp
  iosApp -->|embeds AppKmp framework from| app-kmp
  admin -->|operates product data| backend
  web -->|links users into product| backend
  terraform -->|documents and automates delivery| backend
```

Hard rules:

- `shared` MUST NOT depend on UI, HTTP clients, or repositories. Pure data + validators only.
- `app-kmp` MUST NOT contain Android- or iOS-only packaging concerns; those belong in `androidApp` / `iosApp`.
- `androidApp` and `iosApp` MUST stay thin wrappers — no business logic, no shared screens.
- `backend` MUST consume DTOs from `:shared`. Do not redefine payload shapes.
- `admin` and `web` are **separate Vercel projects**; never combine them or share build configuration across them.

---

## 4. Tech Stack Snapshot

Authoritative versions live in [`gradle/libs.versions.toml`](gradle/libs.versions.toml). Always update via the version catalog, not inline coordinates.

| Area | Choice |
| --- | --- |
| Build | Gradle Kotlin DSL + version catalog |
| Language (JVM/KMP) | Kotlin `2.3.20` |
| Backend runtime | Java `25`, Spring Boot `4.0.6` |
| Backend persistence | PostgreSQL + Exposed `1.2.0` |
| Backend auth | Spring Security + JJWT `0.13.0` |
| Backend docs | SpringDoc `3.0.3` (OpenAPI 3) |
| Concurrency | Coroutines `1.10.2`, virtual threads enabled |
| Shared contracts | kotlinx.serialization `1.11.0`, Konform `0.11.1` |
| App UI | Compose Multiplatform `1.10.3`, Material3 `1.10.0-alpha05` |
| HTTP client | Ktor `3.4.2` (Darwin / OkHttp engines) |
| Android | AGP `9.0.0-alpha06`, compileSdk `36`, minSdk `24`, targetSdk `36` |
| Android wrapper UI | AndroidX Activity Compose `1.13.0` |
| Admin / Web | Next.js App Router, Tailwind CSS, Node.js `20.9+` |
| Infra | Terraform 1.8+, GitHub Actions |

---

## 5. Critical Rules & Constraints (MUST follow)

### 5.1 Shared-First Principle

- Before implementing any feature, **define the DTO and validator in `:shared` first**.
- `backend` and `app-kmp` MUST consume those shared types directly. Redefining payload shapes inside the consuming module is forbidden.
- A change in `:shared` is a contract change; coordinate it across server and client within the same feature work.

### 5.2 Backend Performance & Syntax

- **Runtime:** Use **Java 25** features actively.
- **Concurrency:** Compose **Virtual Threads** with **Kotlin Coroutines** instead of hand-tuned thread pools.
- **Persistence:** PostgreSQL only. Prefer the **Exposed DSL** for queries; raw JDBC is a last resort.
- **API style:** Spring MVC + SpringDoc OpenAPI. Document every public endpoint in OpenAPI.
- **Architecture pattern:** Backend follows **MVC**.

### 5.3 UI Development Strategy

- **Mobile (app-kmp):** Build unified Android/iOS UI with **Compose Multiplatform**. Drop into `expect`/`actual` only for genuinely platform-specific behavior.
- **Architecture pattern:** `app-kmp` follows **MVVM**.
- **Web (admin & web):** Use **Next.js App Router**. UI primitives are built on **shadcn/ui**-style local components (see `admin/components/ui/`).
- **SEO/AEO:** The `web` module owns Google exposure and answer-engine-friendly content; preserve semantic markup and structured metadata when editing.

### 5.4 Infrastructure & Deployment (IaC)

- All infrastructure is managed via code in [`terraform/`](terraform/). Console-only changes are not allowed.
- **Web (admin & web):** Deploy on **Vercel** as two independent projects — never combined.
- Backend deployment targets and infra modules grow under [`terraform/environments/`](terraform/environments/) and [`terraform/modules/`](terraform/modules/).

---

## 6. Prerequisites

Before running anything locally:

- JDK **25** (Gradle sync and backend builds)
- Android SDK reachable via `ANDROID_HOME` or `local.properties` (`sdk.dir=...`)
- Android Studio Panda 3+ for previews and on-device validation
- Xcode for `iosApp`
- Node.js **20.9+** for `admin` and `web`
- Terraform **1.8+** for infra checks

Never assume IntelliJ alone is sufficient for Android UI verification. Use Android Studio, the emulator, or a physical device.

---

## 7. Common Commands

Run from repository root unless noted.

| Task | Command |
| --- | --- |
| Backend dev server | `./gradlew :backend:bootRun` |
| Backend tests | `./gradlew :backend:test` |
| Shared contract tests | `./gradlew :shared:jvmTest` |
| Android debug build | `./gradlew :androidApp:assembleDebug` |
| iOS simulator framework | `./gradlew :app-kmp:compileKotlinIosSimulatorArm64` |
| Open iOS project | `open iosApp/iosApp.xcodeproj` |
| Admin dev | `cd admin && npm install && npm run dev` |
| Admin lint | `cd admin && npm run lint` |
| Web dev | `cd web && npm install && npm run dev` |
| Web lint | `cd web && npm run lint` |
| Terraform format check | `terraform -chdir=terraform fmt -check -recursive` |
| Terraform init | `terraform -chdir=terraform init` |

Sample backend endpoint after `bootRun`: `http://localhost:8080/api/users/sample`.

Swagger UI: `/swagger-ui.html` · OpenAPI JSON: `/v3/api-docs`.

---

## 8. Backend Configuration Contract

The backend uses **Spring profile-based configuration**. The active profile selects which `application-*.yml` is layered on top of the common `application.yml`.

### Profiles

| Profile | File | Purpose |
| --- | --- | --- |
| `local` (default) | `backend/src/main/resources/application-local.yml` | Local dev — localhost DB defaults, dev JWT secret, debug logging, Swagger enabled |
| `prod` | `backend/src/main/resources/application-prod.yml` | Production — env vars **required** (no defaults), INFO logging, Swagger disabled, HikariCP tuning |
| `test` | `backend/src/test/resources/application-test.yml` | Tests — DataSource autoconfig excluded, fixed JWT test values |

Common settings live in [`backend/src/main/resources/application.yml`](backend/src/main/resources/application.yml). Always read it (and the active profile file) for the authoritative current values.

### Selecting a profile

```bash
# default — runs with local profile
./gradlew :backend:bootRun

# explicit
SPRING_PROFILES_ACTIVE=local ./gradlew :backend:bootRun
SPRING_PROFILES_ACTIVE=prod  ./gradlew :backend:bootRun
```

### Env-var contract

| Concern | Env vars |
| --- | --- |
| Database connection | `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` |
| Database pool (prod) | `DB_POOL_MAX`, `DB_POOL_MIN`, `DB_CONNECTION_TIMEOUT_MS` |
| HTTP listener | `SERVER_PORT` |
| JWT auth | `JWT_ISSUER`, `JWT_SECRET` |
| Profile selection | `SPRING_PROFILES_ACTIVE` |

In the `local` profile every env var has a safe default. In the `prod` profile, secrets and DB credentials have **no defaults** — startup fails fast if any are missing.

### Operational notes

- Virtual threads are enabled (`spring.threads.virtual.enabled=true`) regardless of profile.
- Swagger UI: `/swagger-ui.html`; OpenAPI JSON: `/v3/api-docs` (both **disabled** in `prod`).
- **Never commit real secrets.** Production `JWT_SECRET`, DB credentials, and any private values live only in environment / Vercel / CI secret stores.
- Treat any concrete value found inside `application-local.yml` as a dev-only placeholder.

---

## 9. Key Entry Points

Use these as anchors when navigating or extending each surface:

### Backend
- [backend/src/main/kotlin/com/example/app/backend/TemplateBackendApplication.kt](backend/src/main/kotlin/com/example/app/backend/TemplateBackendApplication.kt) — Spring Boot bootstrap
- [backend/src/main/kotlin/com/example/app/backend/api/UserController.kt](backend/src/main/kotlin/com/example/app/backend/api/UserController.kt) — sample controller using shared `UserDTO`
- [backend/src/main/kotlin/com/example/app/backend/config/DatabaseConfig.kt](backend/src/main/kotlin/com/example/app/backend/config/DatabaseConfig.kt) — Exposed ↔ DataSource bridge
- [backend/src/main/kotlin/com/example/app/backend/config/OpenApiConfig.kt](backend/src/main/kotlin/com/example/app/backend/config/OpenApiConfig.kt) — OpenAPI metadata + JWT bearer scheme
- [backend/src/main/kotlin/com/example/app/backend/security/SecurityConfig.kt](backend/src/main/kotlin/com/example/app/backend/security/SecurityConfig.kt) — stateless Spring Security setup
- [backend/src/main/resources/application.yml](backend/src/main/resources/application.yml) — runtime config

### Shared
- [shared/src/commonMain/kotlin/com/example/app/shared/user/UserDTO.kt](shared/src/commonMain/kotlin/com/example/app/shared/user/UserDTO.kt) — canonical DTO + validator pattern
- [shared/src/commonTest/kotlin/com/example/app/shared/user/UserDTOTest.kt](shared/src/commonTest/kotlin/com/example/app/shared/user/UserDTOTest.kt) — contract tests

### App KMP
- [app-kmp/src/commonMain/kotlin/com/example/app/appkmp/TemplateApp.kt](app-kmp/src/commonMain/kotlin/com/example/app/appkmp/TemplateApp.kt) — root Compose entry
- `app-kmp/src/commonMain/kotlin/com/example/app/appkmp/user/UserRepository.kt` — Ktor + shared validator
- `app-kmp/src/commonMain/kotlin/com/example/app/appkmp/user/UserViewModel.kt` — MVVM state
- `app-kmp/src/iosMain/kotlin/com/example/app/appkmp/MainViewController.kt` — UIKit bridge

### Wrappers
- `androidApp/src/main/kotlin/com/example/app/MainActivity.kt` — Android entry
- `iosApp/iosApp/iOSApp.swift` and `ContentView.swift` — iOS entry
- `iosApp/Configuration/Config.xcconfig` — bundle ID, version, `TEAM_ID`

### Admin / Web
- `admin/app/page.tsx`, `admin/app/layout.tsx`, `admin/vercel.json`
- `web/app/page.tsx`, `web/app/layout.tsx`, `web/vercel.json`

### Infra & CI
- [terraform/providers.tf](terraform/providers.tf), [terraform/versions.tf](terraform/versions.tf), [terraform/variables.tf](terraform/variables.tf)
- [.github/workflows/](.github/workflows/) — `pr-labeler.yml`, `pr-scope-guard.yml`, `terraform-check.yml`
- [.github/scripts/pr_scope_guard.py](.github/scripts/pr_scope_guard.py)

---

## 10. Feature Implementation Workflow

For any feature that touches multiple layers, the AI agent works outward from the contract:

1. **Analyze:** Check whether `:shared` already has the data class / validator the feature needs.
2. **Contract:** If missing, add a `@Serializable` DTO and a shared validator in [`shared`](shared/README.md). Run `./gradlew :shared:jvmTest` to confirm contract tests still pass.
3. **Backend:** Implement / extend the Controller and Service in [`backend`](backend/README.md), reusing the `:shared` types and applying Virtual Threads where appropriate.
4. **App UI:** Wire the API through Ktor and build the Compose screen / state / repository in [`app-kmp`](app-kmp/README.md) (`commonMain` first; `androidMain` / `iosMain` only when truly platform-specific).
5. **Wrappers:** Add wrapper-only concerns inside [`androidApp`](androidApp/README.md) or [`iosApp`](iosApp/README.md). Keep them thin.
6. **Web UI:** For operator views, build Next.js pages and shadcn/ui dashboards in [`admin`](admin/README.md). For acquisition / SEO surfaces, work in [`web`](web/README.md).
7. **Infra:** Capture delivery / infrastructure decisions in [`terraform`](terraform/README.md).
8. **Verify:** Run `./gradlew build` to catch cross-module type mismatches before declaring the work done. Add module-specific verification per Section 13.

If a change feels product-specific, UI-specific, or transport-specific, it does **not** belong in `shared`.

---

## 11. PR Workflow & Scope Rules

The repo enforces tight PR scoping via [`.github/workflows/pr-scope-guard.yml`](.github/workflows/pr-scope-guard.yml) and [`.github/labeler.yml`](.github/labeler.yml).

### Required title prefix

Every PR title must start with one of:

`[FE]` · `[BE]` · `[ADMIN]` · `[WEB]` · `[SHARED]` · `[INFRA]` · `[DOCS]` · `[CHORE]`

### Path → label mapping

| Prefix | Paths |
| --- | --- |
| `[FE]` | `app-kmp/**`, `androidApp/**`, `iosApp/**` |
| `[BE]` | `backend/**` |
| `[ADMIN]` | `admin/**` |
| `[WEB]` | `web/**` |
| `[SHARED]` | `shared/**` |
| `[INFRA]` | `terraform/**`, `.github/**` |
| `[DOCS]` | `README.md`, `**/README.md`, `HELP.md` |
| `[CHORE]` | `gradle/**`, `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties`, `.gitignore` |

### Hard rules for PRs

- Do not mix unrelated product surfaces in one PR. Split by prefix.
- Update docs / screenshots when behavior changes.
- Fill out the [PR template](.github/PULL_REQUEST_TEMPLATE.md) including the verification section.
- `main` is protected. Direct pushes are blocked; merge via PR with required checks.

### Commit & staging policy

- After completing work, stage **all created and modified files** with `git add` (per global rule).
- **Never commit unless the user explicitly asks.** Staging is OK; committing is not implicit.

---

## 12. Vercel & Deployment Notes

- Both `admin` and `web` deploy as **independent** Vercel projects from the same repo.
- For each project, set Root Directory = `admin` or `web` in the Vercel UI.
- Each app keeps its own `vercel.json`; do not centralize Vercel config at repo root.
- Keep preview URLs, domains, and access permissions separate between admin and web.

---

## 13. Testing & Verification Expectations

Before claiming a task complete:

- Run the relevant Gradle test target (`:shared:jvmTest`, `:backend:test`, `:androidApp:assembleDebug`, etc.).
- Run `npm run lint` (and `npm run build` if behavior or routing changed) inside `admin` / `web`.
- Run `terraform -chdir=terraform fmt -check -recursive` for infra changes.
- For UI changes, run the dev server / emulator and verify in a real surface — type-checking is not feature verification.
- Note explicitly anything that could not be verified locally.

---

## 14. What Belongs Where (Quick Reference)

| You're touching... | Put it in... |
| --- | --- |
| A DTO, enum, or value object used by both server and client | `shared/` |
| A validator both server and client must agree on | `shared/` |
| A screen, view model, repository, or platform adapter | `app-kmp/` |
| Android manifest, launcher icon, signing, packaging | `androidApp/` |
| Xcode project, Swift entry, signing, capabilities | `iosApp/` |
| HTTP endpoint, persistence, auth, OpenAPI metadata | `backend/` |
| Internal-only dashboards, support tools, moderation UI | `admin/` |
| Marketing pages, SEO/AEO content, app handoff | `web/` |
| Provider versions, environment stack, IaC modules | `terraform/` |
| Workflow, label rule, scope guard, PR template | `.github/` |

---

## 15. Non-Negotiables (Things Agents Must Not Do)

**Architecture & contracts**

- Do not bypass `:shared` to redefine a DTO already shared between backend and app.
- Do not put feature logic in `androidApp` or `iosApp` — they are wrappers only.
- Do not bundle `admin` and `web` deployment together.

**Code quality**

- **No hallucinations.** Do not invent or arbitrarily bump library versions; the version catalog (`gradle/libs.versions.toml`) is authoritative.
- **Clean architecture.** `backend` follows **MVC**; `app-kmp` follows **MVVM**. Do not blur these patterns.
- **Efficiency.** Do not add unnecessary dependencies. Reuse what's already in the version catalog; justify any new entry.

**Operations & secrets**

- Do not commit `JWT_SECRET`, DB credentials, signing keys, or any value from `local.properties` / `*.xcconfig` (`TEAM_ID`).
- Do not skip the PR title prefix or mix surfaces across modules in one PR.
- Do not add Gradle subprojects without updating `settings.gradle.kts` and the version catalog.
- Do not run `git commit` autonomously; staging only, commits on explicit user request.

---

## 16. When You Need More Context

Always start from the module README before diving into source:

- [README.md](README.md) — repo-level overview & quick start
- [backend/README.md](backend/README.md) · [shared/README.md](shared/README.md) · [app-kmp/README.md](app-kmp/README.md)
- [androidApp/README.md](androidApp/README.md) · [iosApp/README.md](iosApp/README.md)
- [admin/README.md](admin/README.md) · [web/README.md](web/README.md)
- [terraform/README.md](terraform/README.md) · [terraform/environments/README.md](terraform/environments/README.md) · [terraform/modules/README.md](terraform/modules/README.md)
- [.github/AUTOMATION.md](.github/AUTOMATION.md)

Module READMEs override this file when there is a conflict; this file overrides general defaults.
