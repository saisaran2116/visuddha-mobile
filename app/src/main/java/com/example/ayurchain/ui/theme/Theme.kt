package com.example.ayurchain.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = AyurGreenLight,
    secondary = AyurOrange,
    tertiary = AyurBeige,
    background = AyurCharcoal,
    surface = AyurCharcoal,
    onPrimary = White,
    onSecondary = White,
    onTertiary = AyurCharcoal,
    onBackground = White,
    onSurface = White,
    error = StatusRed,
    onError = White,
    // Additional colors for better mobile compatibility
    primaryContainer = AyurGreenDark,
    onPrimaryContainer = White,
    secondaryContainer = AyurOrange.copy(alpha = 0.3f),
    onSecondaryContainer = White,
    tertiaryContainer = AyurBeigeDark,
    onTertiaryContainer = AyurCharcoal
)

private val LightColorScheme = lightColorScheme(
    primary = AyurGreen,
    secondary = AyurOrange,
    tertiary = AyurBeige,
    background = AyurBeige,
    surface = White,
    onPrimary = White,
    onSecondary = White,
    onTertiary = AyurCharcoal,
    onBackground = AyurCharcoal,
    onSurface = AyurCharcoal,
    error = StatusRed,
    onError = White,
    surfaceVariant = AyurLightGrey,
    onSurfaceVariant = AyurCharcoal,
    // Additional colors for better mobile compatibility
    primaryContainer = AyurGreenLight,
    onPrimaryContainer = White,
    secondaryContainer = AyurOrange.copy(alpha = 0.2f),
    onSecondaryContainer = AyurCharcoal,
    tertiaryContainer = AyurBeigeDark,
    onTertiaryContainer = AyurCharcoal
)

@Composable
fun VisuddhaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled to maintain brand consistency
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}