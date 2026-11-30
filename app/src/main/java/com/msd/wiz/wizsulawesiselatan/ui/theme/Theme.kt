package com.msd.wiz.wizsulawesiselatan.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

// Strict WIZ 2-Color Brand Palette (Emerald Green & Warm Orange) - No system blue overrides
private val ExpressiveDarkColorScheme = darkColorScheme(
    primary = WizPrimaryGreenLight,
    onPrimary = Color.White,
    primaryContainer = WizPrimaryGreenDark,
    onPrimaryContainer = WizPrimaryContainer,
    secondary = WizOrangeAccent,
    onSecondary = Color.Black,
    secondaryContainer = WizOrangeDark,
    onSecondaryContainer = WizOrangeContainer,
    tertiary = WizOrangeLight,
    onTertiary = Color.Black,
    tertiaryContainer = WizDarkSurfaceContainerHigh,
    onTertiaryContainer = WizOrangeLight,
    background = WizDarkBg,
    onBackground = WizDarkTextPrimary,
    surface = WizDarkSurface,
    onSurface = WizDarkTextPrimary,
    surfaceVariant = WizDarkSurfaceVariant,
    onSurfaceVariant = WizDarkTextMuted,
    surfaceContainerLow = WizDarkSurfaceContainerLow,
    surfaceContainer = WizDarkSurfaceContainer,
    surfaceContainerHigh = WizDarkSurfaceContainerHigh,
    surfaceContainerHighest = WizDarkSurfaceContainerHighest,
    outline = WizDarkOutline,
    outlineVariant = WizDarkOutlineVariant
)

private val ExpressiveLightColorScheme = lightColorScheme(
    primary = WizPrimaryGreen,
    onPrimary = Color.White,
    primaryContainer = WizPrimaryContainer,
    onPrimaryContainer = WizOnPrimaryContainer,
    secondary = WizOrangeAccent,
    onSecondary = Color.White,
    secondaryContainer = WizOrangeContainer,
    onSecondaryContainer = WizOnOrangeContainer,
    tertiary = WizOrangeAccent,
    onTertiary = Color.White,
    tertiaryContainer = WizOrangeContainer,
    onTertiaryContainer = WizOnOrangeContainer,
    background = WizBgLight,
    onBackground = WizTextDark,
    surface = WizSurfaceLight,
    onSurface = WizTextDark,
    surfaceVariant = Color(0xFFEFF8F4),
    onSurfaceVariant = WizTextMuted,
    surfaceContainerLow = WizSurfaceContainerLow,
    surfaceContainer = WizSurfaceContainer,
    surfaceContainerHigh = WizSurfaceContainerHigh,
    surfaceContainerHighest = WizSurfaceContainerHighest,
    outline = WizOutlineLight,
    outlineVariant = WizOutlineVariantLight
)

val MaterialYouShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun WIZSulawesiSelatanTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    dynamicColor: Boolean = false, // Strictly 2 WIZ Logo Brand Colors (Hijau Emerald & Oranye Warm)
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val context = LocalContext.current
    val baseColorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> ExpressiveDarkColorScheme
        else -> ExpressiveLightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = baseColorScheme,
        typography = Typography,
        shapes = MaterialYouShapes,
        content = content
    )
}

