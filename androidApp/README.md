# androidApp

Thin Android wrapper for App Template.

This module exists to launch, package, and ship the shared app core on Android. It should stay deliberately small: Android-specific setup lives here, while product logic lives in `:app-kmp`.

## Responsibilities

- Android application packaging
- `applicationId`, SDK levels, and manifest wiring
- Launcher activity
- App icons and Android resources
- Compose host setup for the shared UI

## Tech Stack

| Area | Choice |
| --- | --- |
| Build | Android Gradle Plugin `9.0.0-alpha06` |
| Language | Kotlin `2.3.20` |
| UI host | AndroidX Activity Compose `1.13.0` |
| Compile SDK | `36` |
| Min SDK | `24` |
| Target SDK | `36` |

## Dependency Boundary

```text
androidApp --> app-kmp --> shared
```

`androidApp` should depend on `:app-kmp`, not reimplement feature logic itself.

## Key Files

- `src/main/kotlin/com/example/app/MainActivity.kt`
  Android entry point that renders `TemplateApp()`.
- `src/main/AndroidManifest.xml`
  Android application declaration.
- `src/main/res/`
  Launcher icons and Android resources.

## What Belongs Here

- Android-specific permissions
- Splash, launcher, and manifest setup
- Store-ready packaging configuration
- Platform-only integrations that cannot live in KMP

## What Should Stay Out

- Shared UI feature code
- Shared repositories and view models
- Shared DTO and validator definitions

Those belong in `:app-kmp` and `:shared`.

## Preview and Validation

- Prefer Android Studio previews when you want a fast visual loop.
- For final UI confidence, use the Android emulator or a physical device.
- IntelliJ IDEA remains a good editor and Gradle front-end, but not the primary preview surface for this Android KMP arrangement.

## Commands

```bash
./gradlew :androidApp:assembleDebug
```

If Android Studio cannot find the SDK, define `ANDROID_HOME` or add `sdk.dir=...` to the root `local.properties`.
