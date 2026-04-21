@file:Suppress("FunctionName")

package com.example.app.appkmp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.app.appkmp.user.UserScreen

private val wattaGattaColors = lightColorScheme(
    primary = Color(0xFF0B6E4F),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFFD98E04),
    onSecondary = Color(0xFF1E1E1E),
    background = Color(0xFFF4EFE4),
    onBackground = Color(0xFF1C1A16),
    surface = Color(0xFFFFFBF3),
    onSurface = Color(0xFF1C1A16),
)

@Preview
@Composable
fun TemplateApp() {
    MaterialTheme(colorScheme = wattaGattaColors) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            UserScreen()
        }
    }
}
