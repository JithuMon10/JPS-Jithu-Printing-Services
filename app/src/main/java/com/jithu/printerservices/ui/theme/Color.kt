package com.jithu.printerservices.ui.theme

import androidx.compose.ui.graphics.Color

// Background Layers (Clean & Bright)
val SurfaceBackground = Color(0xFFF8F9FB)      // Soft off-white base
val SurfaceElevated01 = Color(0xFFFFFFFF)      // Pure white cards
val SurfaceElevated02 = Color(0xFFF3F4F6)      // Subtle gray for dialogs
val SurfaceElevated03 = Color(0xFFE5E7EB)      // Borders and dividers

// Accent & Status Colors
val AccentPrimary = Color(0xFF2563EB)          // Professional blue (primary actions)
val AccentSecondary = Color(0xFF7C3AED)        // Purple (secondary actions)
val AccentSuccess = Color(0xFF10B981)          // Fresh green (money received, completed)
val AccentWarning = Color(0xFFF59E0B)          // Warm amber (partial payment, pending)
val AccentDanger = Color(0xFFEF4444)           // Vibrant red (debt, overdue)

// Typography Colors
val TextPrimary = Color(0xFF111827)            // Almost black for headings
val TextSecondary = Color(0xFF6B7280)          // Medium gray for body
val TextTertiary = Color(0xFF9CA3AF)           // Light gray for labels

// Functional Aliases
val SuccessGreen = AccentSuccess
val PendingOrange = AccentWarning
val DebtRed = AccentDanger
val PaidBlue = AccentPrimary

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Gradients (Optional, for premium feel)
val GradientSoftBlue = listOf(Color(0xFFEFF6FF), Color(0xFFDBEAFE))
val GradientSoftLavender = listOf(Color(0xFFF5F3FF), Color(0xFFEDE9FE))

// Dark Theme placeholders (if needed later, but we focus on Light theme for now)
val DarkGradientSoftBlue = listOf(Color(0xFF1E3A8A), Color(0xFF1E40AF))
val DarkGradientSoftLavender = listOf(Color(0xFF4C1D95), Color(0xFF5B21B6))
val PrimaryAccent = AccentPrimary
val SecondaryAccent = AccentSecondary