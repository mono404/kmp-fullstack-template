# kmp-fullstack-template

A Kotlin-first monorepo for building the App Template product across backend, Android, iOS, admin tooling, and the marketing web without duplicating API contracts.

The repository is organized around one simple rule:

> define shared contracts once, build product logic once, and wrap each platform as thinly as possible.

## Overview

`kmp-fullstack-template` is split into a small set of focused modules:

| Module | Role | Stack |
| --- | --- | --- |
| [`backend`](./backend/README.md) | Spring Boot API server | Spring Boot, PostgreSQL, Exposed, JWT |
| [`shared`](./shared/README.md) | Shared DTOs and validation rules | Kotlin Multiplatform, Kotlinx Serialization, Konform |
| [`app-kmp`](./app-kmp/README.md) | Shared app UI and application logic | Kotlin Multiplatform, Compose Multiplatform, MVVM, Ktor |
| [`androidApp`](./androidApp/README.md) | Thin Android launcher and packaging layer | Android Gradle Plugin, AndroidX Activity Compose |
| [`iosApp`](./iosApp/README.md) | Thin iOS wrapper and Xcode project | SwiftUI, Xcode, `AppKmp` framework |
| [`admin`](./admin/README.md) | Internal dashboard for operations and support | Next.js, Tailwind CSS, shadcn/ui, Vercel |
| [`web`](./web/README.md) | Marketing, acquisition, and app-porting web surface | Next.js, Tailwind CSS, Vercel |
| [`terraform`](./terraform/README.md) | Infrastructure documentation and IaC baseline | Terraform, GitHub Actions |

## Architecture

```mermaid
flowchart LR
  backend -->|uses shared contracts| shared
  app-kmp -->|uses shared contracts| shared
  androidApp -->|launches| app-kmp
  iosApp -->|embeds framework from| app-kmp
  admin -->|operates product data| backend
  web -->|links users into product| backend
  terraform -->|documents and automates delivery| backend
```

## Repository Layout

```text
kmp-fullstack-template/
├── admin/        # Next.js admin dashboard deployed as its own Vercel project
├── androidApp/   # Android launcher, manifest, resources, packaging
├── app-kmp/      # Shared Compose UI, app logic, repositories, platform adapters
├── backend/      # Spring Boot API server
├── iosApp/       # Xcode wrapper for the shared KMP framework
├── shared/       # DTOs, validators, cross-layer contracts
├── terraform/    # Infrastructure-as-code baseline and delivery docs
├── web/          # Marketing and SEO/AEO-facing web app on Vercel
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

## Why This Layout

- `shared` stays small and stable so backend and app can agree on the same payloads.
- `app-kmp` is where most product work happens: screens, state, repositories, and platform abstractions.
- `androidApp` and `iosApp` stay thin so platform-specific setup does not leak into shared product code.
- `backend` can evolve independently while still compiling against the same contracts the app consumes.
- `admin` and `web` stay separate from the mobile shell so operational UI and acquisition UI do not leak into the app runtime.
- `terraform` keeps infra and CI/CD decisions versioned alongside product code.

## Tech Stack

| Area | Current choice |
| --- | --- |
| Build | Gradle Kotlin DSL, version catalog (`gradle/libs.versions.toml`) |
| Language | Kotlin `2.3.20` |
| Backend | Spring Boot `4.0.5`, Java `25`, PostgreSQL, Exposed, Spring Security, JWT, SpringDoc |
| Shared contracts | Kotlinx Serialization `1.11.0`, Konform `0.11.1` |
| App core | Compose Multiplatform `1.10.3`, MVVM, Ktor Client `3.4.2`, Coroutines `1.10.2` |
| Android wrapper | Android Gradle Plugin `9.0.0-alpha06`, Android SDK `36` |
| Admin | Next.js App Router, Tailwind CSS, shadcn/ui, Vercel |
| Web | Next.js App Router, Tailwind CSS, Vercel |
| Infra | Terraform + GitHub Actions |

## Prerequisites

- JDK 25 for Gradle sync and backend builds
- Android SDK installed and discoverable through `ANDROID_HOME` or `local.properties`
- Android Studio Panda 3 or newer if you want Android Studio previews
- Xcode installed for `iosApp`
- Node.js 20.9+ for `admin` and `web`
- Terraform 1.8+ for local infra checks

## Android Workflow

- `app-kmp` and `shared` use the Android KMP library plugin with AGP `9.0.0-alpha06`.
- IntelliJ IDEA is fine for editing, build orchestration, and general coding.
- Compose previews should be treated as an Android Studio or emulator/device workflow, not an IntelliJ-first workflow.
- Real UI validation should happen in Android Studio, the Android emulator, or on-device.

## Vercel Workflow

- `admin` and `web` are designed to be deployed as separate Vercel projects from the same monorepo.
- In Vercel, import the repository once per project and set the Root Directory to `admin` or `web`.
- Each app includes its own `vercel.json` so the framework and basic commands stay local to the module.

## Quick Start

### Run the backend

```bash
./gradlew :backend:bootRun
```

The sample API will be available at `http://localhost:8080/api/users/sample`.

### Build the Android app

```bash
./gradlew :androidApp:assembleDebug
```

### Compile the shared iOS framework

```bash
./gradlew :app-kmp:compileKotlinIosSimulatorArm64
```

### Start the admin dashboard

```bash
cd admin
npm install
npm run dev
```

### Start the marketing web

```bash
cd web
npm install
npm run dev
```

### Open the iOS wrapper

```bash
open iosApp/iosApp.xcodeproj
```

## Common Commands

| Task | Command |
| --- | --- |
| Verify shared contracts | `./gradlew :shared:jvmTest` |
| Run backend tests | `./gradlew :backend:test` |
| Build Android wrapper | `./gradlew :androidApp:assembleDebug` |
| Compile iOS simulator framework | `./gradlew :app-kmp:compileKotlinIosSimulatorArm64` |
| Run admin lint | `cd admin && npm run lint` |
| Run web lint | `cd web && npm run lint` |
| Format-check Terraform | `terraform -chdir=terraform fmt -check -recursive` |

## Development Flow

1. Change or add DTOs and validators in [`shared`](./shared/README.md).
2. Build screens, state, and repositories in [`app-kmp`](./app-kmp/README.md).
3. Keep Android-specific launcher concerns inside [`androidApp`](./androidApp/README.md).
4. Keep iOS-specific wrapper and signing concerns inside [`iosApp`](./iosApp/README.md).
5. Implement or extend API behavior in [`backend`](./backend/README.md).
6. Build operations tooling in [`admin`](./admin/README.md) and acquisition surfaces in [`web`](./web/README.md).
7. Capture delivery and infrastructure decisions in [`terraform`](./terraform/README.md).

This flow keeps the contract layer explicit and makes AI-assisted changes safer across the whole repo.
