# iosApp

Thin iOS wrapper for App Template.

This directory contains the Xcode project that hosts the shared KMP app core on iOS. The Swift layer should stay light and focus on app lifecycle, signing, and native packaging concerns.

## Responsibilities

- Xcode project and scheme
- iOS app lifecycle and SwiftUI shell
- Code signing and bundle configuration
- Embedding the `AppKmp` framework built from `:app-kmp`

## Tech Stack

| Area | Choice |
| --- | --- |
| UI shell | SwiftUI |
| Native project | Xcode |
| Shared UI source | `AppKmp` framework from `:app-kmp` |
| Bridge style | `UIViewControllerRepresentable` hosting `MainViewController()` |

## Dependency Boundary

```text
iosApp --> AppKmp framework <-- app-kmp --> shared
```

## Key Files

- `iosApp/ContentView.swift`
  SwiftUI wrapper that renders the shared Compose controller.
- `iosApp/iOSApp.swift`
  iOS application entry point.
- `Configuration/Config.xcconfig`
  Bundle ID, marketing version, and signing-related configuration.
- `iosApp.xcodeproj/project.pbxproj`
  Xcode project wired to Gradle for framework embedding.

## Build Integration

The Xcode project expects Gradle to provide the iOS framework from `:app-kmp`. In practice, the wrapper is just a shell around the shared Kotlin UI.

Open the project with:

```bash
open iosApp/iosApp.xcodeproj
```

## Setup Notes

- Fill `TEAM_ID` in `Configuration/Config.xcconfig` before signing for a device.
- Keep feature logic in `:app-kmp`, not in Swift files.
- Use this wrapper for iOS-only configuration such as signing, permissions, and native integrations.

## What Should Stay Here

- App icons and bundle settings
- Native entitlements and iOS capabilities
- App Store packaging concerns

## What Should Stay Out

- Shared screens
- Shared repositories and feature state
- Shared DTO and validation code

Those should remain in `:app-kmp` and `:shared`.
