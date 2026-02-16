package com.vybe.app.presentation.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// --- Dark Theme Colors ---
val DarkBackground = Color(0xFF0A0A12)
val DarkBackgroundAlt = Color(0xFF0E0F18)
val DarkForeground = Color(0xFFE8E6F0)
val DarkSurface = Color(0xFF13141F)
val DarkSurfaceHover = Color(0xFF1B1C2A)
val DarkBorder = Color(0xFF1F2036)
val DarkMuted = Color(0xFF8086B0)

// --- Light Theme Colors ---
val LightBackground = Color(0xFFFAF8F5)
val LightBackgroundAlt = Color(0xFFF3F0EB)
val LightForeground = Color(0xFF1A1A2E)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceHover = Color(0xFFF5F3F0)
val LightBorder = Color(0xFFE5E2DC)
val LightMuted = Color(0xFF6B6B80)

// --- Shared Accent Colors ---
val Accent = Color(0xFFB78AF7)
val AccentPink = Color(0xFFF0ABFC)
val AccentCyan = Color(0xFF67E8F9)
val AccentCoral = Color(0xFFFDA4AF)
val LightAccent = Color(0xFF9B6FE0)

// --- Gradient Colors ---
val GradientStart = Color(0xFFC084FC)
val GradientMid = Color(0xFFA78BFA)
val GradientEnd = Color(0xFF818CF8)

val TextGradient1 = Color(0xFFFDA4AF)
val TextGradient2 = Color(0xFFF0ABFC)
val TextGradient3 = Color(0xFFB78AF7)
val TextGradient4 = Color(0xFF67E8F9)

// --- Status Colors ---
val Success = Color(0xFF4ADE80)
val Warning = Color(0xFFFBBF24)
val Error = Color(0xFFF87171)
val Info = Color(0xFF60A5FA)

@Immutable
data class VybeColorScheme(
    val background: Color,
    val backgroundAlt: Color,
    val foreground: Color,
    val surface: Color,
    val surfaceHover: Color,
    val border: Color,
    val muted: Color,
    val accent: Color,
    val accentPink: Color,
    val accentCyan: Color,
    val accentCoral: Color,
    val success: Color,
    val warning: Color,
    val error: Color,
    val info: Color,
    val isDark: Boolean,
) {
    val buttonGradient: Brush
        get() = Brush.horizontalGradient(
            colors = listOf(GradientStart, GradientMid, GradientEnd)
        )

    val textGradient: Brush
        get() = Brush.horizontalGradient(
            colors = listOf(TextGradient1, TextGradient2, TextGradient3, TextGradient4)
        )

    val auroraGradient: Brush
        get() = Brush.verticalGradient(
            colors = listOf(
                accent.copy(alpha = 0.15f),
                accentPink.copy(alpha = 0.1f),
                accentCyan.copy(alpha = 0.08f),
                background,
            )
        )
}

val DarkVybeColorScheme = VybeColorScheme(
    background = DarkBackground,
    backgroundAlt = DarkBackgroundAlt,
    foreground = DarkForeground,
    surface = DarkSurface,
    surfaceHover = DarkSurfaceHover,
    border = DarkBorder,
    muted = DarkMuted,
    accent = Accent,
    accentPink = AccentPink,
    accentCyan = AccentCyan,
    accentCoral = AccentCoral,
    success = Success,
    warning = Warning,
    error = Error,
    info = Info,
    isDark = true,
)

val LightVybeColorScheme = VybeColorScheme(
    background = LightBackground,
    backgroundAlt = LightBackgroundAlt,
    foreground = LightForeground,
    surface = LightSurface,
    surfaceHover = LightSurfaceHover,
    border = LightBorder,
    muted = LightMuted,
    accent = LightAccent,
    accentPink = AccentPink,
    accentCyan = AccentCyan,
    accentCoral = AccentCoral,
    success = Success,
    warning = Warning,
    error = Error,
    info = Info,
    isDark = false,
)

val LocalVybeColorScheme = staticCompositionLocalOf { DarkVybeColorScheme }
