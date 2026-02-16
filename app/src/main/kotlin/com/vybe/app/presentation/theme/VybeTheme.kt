package com.vybe.app.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import com.google.accompanist.systemuicontroller.rememberSystemUiController

private val DarkMaterial3Scheme = darkColorScheme(
    primary = Accent,
    onPrimary = DarkForeground,
    primaryContainer = DarkSurfaceHover,
    onPrimaryContainer = DarkForeground,
    secondary = AccentPink,
    onSecondary = DarkForeground,
    secondaryContainer = DarkSurfaceHover,
    onSecondaryContainer = DarkForeground,
    tertiary = AccentCyan,
    onTertiary = DarkForeground,
    tertiaryContainer = DarkSurfaceHover,
    onTertiaryContainer = DarkForeground,
    background = DarkBackground,
    onBackground = DarkForeground,
    surface = DarkSurface,
    onSurface = DarkForeground,
    surfaceVariant = DarkSurfaceHover,
    onSurfaceVariant = DarkMuted,
    outline = DarkBorder,
    outlineVariant = DarkBorder,
    error = Error,
    onError = DarkForeground,
)

private val LightMaterial3Scheme = lightColorScheme(
    primary = LightAccent,
    onPrimary = LightBackground,
    primaryContainer = LightSurfaceHover,
    onPrimaryContainer = LightForeground,
    secondary = AccentPink,
    onSecondary = LightForeground,
    secondaryContainer = LightSurfaceHover,
    onSecondaryContainer = LightForeground,
    tertiary = AccentCyan,
    onTertiary = LightForeground,
    tertiaryContainer = LightSurfaceHover,
    onTertiaryContainer = LightForeground,
    background = LightBackground,
    onBackground = LightForeground,
    surface = LightSurface,
    onSurface = LightForeground,
    surfaceVariant = LightSurfaceHover,
    onSurfaceVariant = LightMuted,
    outline = LightBorder,
    outlineVariant = LightBorder,
    error = Error,
    onError = LightBackground,
)

@Composable
fun VybeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val vybeColors = if (darkTheme) DarkVybeColorScheme else LightVybeColorScheme
    val materialScheme = if (darkTheme) DarkMaterial3Scheme else LightMaterial3Scheme
    val vybeTypography = VybeTypography()
    val vybeShapes = VybeShapes()
    val vybeSpacing = VybeSpacing()

    val systemUiController = rememberSystemUiController()
    SideEffect {
        systemUiController.setSystemBarsColor(
            color = vybeColors.background,
            darkIcons = !darkTheme,
        )
    }

    CompositionLocalProvider(
        LocalVybeColorScheme provides vybeColors,
        LocalVybeTypography provides vybeTypography,
        LocalVybeShapes provides vybeShapes,
        LocalVybeSpacing provides vybeSpacing,
    ) {
        MaterialTheme(
            colorScheme = materialScheme,
            typography = vybeTypography.toMaterial3Typography(),
            shapes = vybeShapes.toMaterial3Shapes(),
            content = content,
        )
    }
}

object VybeTheme {
    val colors: VybeColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalVybeColorScheme.current

    val typography: VybeTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalVybeTypography.current

    val shapes: VybeShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalVybeShapes.current

    val spacing: VybeSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalVybeSpacing.current
}
