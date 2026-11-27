package com.btpformation.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** Jaune de sécurité utilisé pour l'identité de l'application. */
val SafetyYellow = Color(0xFFFFC107)
val Slate = Color(0xFF263238)

private val LightColors = lightColorScheme(
    primary = Slate,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE082),
    onPrimaryContainer = Color(0xFF261A00),
    secondary = Color(0xFFEF6C00),
    onSecondary = Color.White,
    background = Color(0xFFFFFBF5),
    onBackground = Color(0xFF1C1B17),
    surface = Color(0xFFFFFBF5),
    onSurface = Color(0xFF1C1B17),
    surfaceVariant = Color(0xFFF1E9D8),
    onSurfaceVariant = Color(0xFF4D4639),
    error = Color(0xFFB3261E),
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    outline = Color(0xFF7F7667)
)

private val DarkColors = darkColorScheme(
    primary = SafetyYellow,
    onPrimary = Color(0xFF261A00),
    primaryContainer = Color(0xFF5A4300),
    onPrimaryContainer = Color(0xFFFFE082),
    secondary = Color(0xFFFFB74D),
    onSecondary = Color(0xFF2B1700),
    background = Color(0xFF14120E),
    onBackground = Color(0xFFE8E2D8),
    surface = Color(0xFF14120E),
    onSurface = Color(0xFFE8E2D8),
    surfaceVariant = Color(0xFF2B271F),
    onSurfaceVariant = Color(0xFFCFC6B4),
    error = Color(0xFFF2B8B5),
    errorContainer = Color(0xFF601410),
    onErrorContainer = Color(0xFFF9DEDC),
    outline = Color(0xFF998F80)
)

@Composable
fun BtpTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
