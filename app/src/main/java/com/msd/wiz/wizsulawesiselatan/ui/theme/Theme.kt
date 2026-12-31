package com.msd.wiz.wizsulawesiselatan.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

// Strict WIZ 2-Color Brand Palette (Emerald Green & Warm Orange) on Obsidian Emerald Dark surfaces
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

// Strict WIZ 2-Color Brand Palette (Emerald Green & Warm Orange) on One UI Airy Light surfaces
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
    surfaceVariant = WizSurfaceContainerHigh,
    onSurfaceVariant = WizTextMuted,
    surfaceContainerLow = WizSurfaceContainerLow,
    surfaceContainer = WizSurfaceContainer,
    surfaceContainerHigh = WizSurfaceContainerHigh,
    surfaceContainerHighest = WizSurfaceContainerHighest,
    outline = WizOutlineLight,
    outlineVariant = WizOutlineVariantLight
)

// Samsung One UI generous rounded corner tokens
val MaterialYouShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp)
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
