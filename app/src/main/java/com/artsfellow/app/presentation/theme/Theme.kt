package com.artsfellow.app.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// CompositionLocal to provide theme state globally
val LocalThemeMode = staticCompositionLocalOf<MutableState<Boolean>> {
    error("No ThemeMode provided")
}

private val DarkColorScheme = darkColorScheme(
    primary = MidnightArtisticAccent,
    secondary = MidnightArtisticAccent,
    tertiary = TertiaryGold,
    background = MidnightArtisticBackground,
    surface = MidnightArtisticBackground.copy(alpha = 0.8f),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = DeepBlack,
    onBackground = Color.White,
    onSurface = Color.White,
    surfaceVariant = MidnightArtisticBackground.copy(alpha = 0.5f),
    outlineVariant = Color.White.copy(alpha = 0.1f)
)

private val LightColorScheme = lightColorScheme(
    primary = SecondaryCyan,
    secondary = SecondaryCyan,
    tertiary = TertiaryGold,
    background = PureWhite,
    surface = GalleryWhite,
    onPrimary = PureWhite,
    onSecondary = PureWhite,
    onTertiary = PureWhite,
    onBackground = TextDark,
    onSurface = TextDark,
    surfaceVariant = LightSurface,
    outlineVariant = Color.Black.copy(alpha = 0.05f)
)

@Composable
fun ARTsFellowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Disable for pixel-perfect branding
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
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
