package com.example.app.appkmp.platform

import platform.UIKit.UIDevice

actual fun backendBaseUrl(): String = "http://127.0.0.1:8080"

actual fun currentPlatformLabel(): String = buildString {
    append(UIDevice.currentDevice.systemName())
    append(" ")
    append(UIDevice.currentDevice.systemVersion)
}
