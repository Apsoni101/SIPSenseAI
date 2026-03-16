package com.aps.sipsenseai.core.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.aps.sipsenseai.core.typography.AppTypography

/* ── Brand gradient ── */
private val BrandPrimary = Color(0xFF0F9D58)
private val BrandPrimaryDark = Color(0xFF0A6E3F)

/* ── Error ── */
private val ErrorRed = Color(0xFFEF4444)

/* ════════════════════ LIGHT ════════════════════ */
private val LightColorScheme = lightColorScheme(

    primary = BrandPrimary,
    onPrimary = Color.White,

    secondary = BrandPrimaryDark,
    onSecondary = Color.White,

    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF1A1A1A),

    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A1A1A),

    surfaceVariant = Color(0xFFF9FAFB),
    onSurfaceVariant = Color(0xFF6B7280),

    outline = Color(0xFFE5E7EB),


    error = ErrorRed,
    onError = Color.White,
)

/* ════════════════════ DARK ════════════════════ */
private val DarkColorScheme = darkColorScheme(

    primary = BrandPrimary,
    onPrimary = Color.White,

    secondary = BrandPrimaryDark,
    onSecondary = Color.White,

    background = Color(0xFF121212),
    onBackground = Color(0xFFF5F5F5),

    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFF5F5F5),

    surfaceVariant = Color(0xFF2A2A2A),
    onSurfaceVariant = Color(0xFFA0A0A0),

    outline = Color(0xFF333333),

    error = ErrorRed,
    onError = Color.White,
)

@Composable
fun SIPSenseAITheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}