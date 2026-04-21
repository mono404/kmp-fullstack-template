package com.example.app.appkmp.platform

actual fun backendBaseUrl(): String = "http://127.0.0.1:8080"

actual fun currentPlatformLabel(): String = System.getProperty("java.vm.name") ?: "JVM"
