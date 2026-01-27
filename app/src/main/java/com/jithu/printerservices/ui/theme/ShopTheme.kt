package com.jithu.printerservices.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable

// Functional "Shop" Colors
val ShopPrimary = Color(0xFF2196F3) // Reliable Blue
val ShopBackground = Color(0xFFF5F5F5) // Clean White/Grey
val ShopSurface = Color(0xFFFFFFFF)
val ShopSuccess = Color(0xFF4CAF50) // Paid/Done
val ShopWarning = Color(0xFFFF9800) // Pending/Due Soon
val ShopError = Color(0xFFF44336) // Unpaid
val ShopTextPrimary = Color(0xFF212121) // High Contrast Black
val ShopTextSecondary = Color(0xFF757575) // Muted Grey
val ShopDivider = Color(0xFFE0E0E0)

private val ShopColorScheme = lightColorScheme(
    primary = ShopPrimary,
    onPrimary = Color.White,
    secondary = ShopWarning,
    onSecondary = Color.Black,
    tertiary = ShopError,
    onTertiary = Color.White,
    background = ShopBackground,
    onBackground = ShopTextPrimary,
    surface = ShopSurface,
    onSurface = ShopTextPrimary,
    surfaceVariant = Color(0xFFEEEEEE),
    onSurfaceVariant = ShopTextSecondary,
    outline = ShopDivider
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
