package com.jithu.printerservices.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable

// Functional "Shop" Colors - Professional & Calm
val ShopPrimary = Color(0xFF2563EB) // Professional Blue (Inter/Tailwind blue-600)
val ShopBackground = Color(0xFFF1F5F9) // Slate-100 (Calm Grey)
val ShopSurface = Color(0xFFFFFFFF)
val ShopSuccess = Color(0xFF10B981) // Emerald-500 (Calm Green)
val ShopWarning = Color(0xFFF59E0B) // Amber-500
val ShopDestructive = Color(0xFFEF4444) // Red-500
val ShopTextPrimary = Color(0xFF0F172A) // Slate-900
val ShopTextSecondary = Color(0xFF64748B) // Slate-500
val ShopDivider = Color(0xFFE2E8F0) // Slate-200

private val ShopColorScheme = lightColorScheme(
    primary = ShopPrimary,
    onPrimary = Color.White,
    secondary = ShopTextSecondary,
    onSecondary = Color.White,
    tertiary = ShopWarning,
    background = ShopBackground,
    onBackground = ShopTextPrimary,
    surface = ShopSurface,
    onSurface = ShopTextPrimary,
    surfaceVariant = ShopBackground,
    onSurfaceVariant = ShopTextSecondary,
    outline = ShopDivider,
    error = ShopDestructive
)

@Composable
fun ShopTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ShopColorScheme,
        typography = Typography, // Reusing existing typography but emphasizing clarity
        content = content
    )
}
