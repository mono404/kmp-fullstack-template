package com.example.app.appkmp.platform

import android.os.Build

actual fun backendBaseUrl(): String = "http://10.0.2.2:8080"

actual fun currentPlatformLabel(): String = "Android API ${Build.VERSION.SDK_INT}"
