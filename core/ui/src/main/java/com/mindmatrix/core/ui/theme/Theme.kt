package com.mindmatrix.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

// ── Paryavaran-Kavalu (Project 80) — Eco Green accent dark theme ───────────
private val ParyavaranDarkColorScheme = darkColorScheme(
    primary          = EcoGreen,
    onPrimary        = DarkBackground,
    primaryContainer = EcoGreenDark,
    onPrimaryContainer = OnDarkPrimary,
    secondary        = InfoBlue,
    onSecondary      = DarkBackground,
    tertiary         = WarningAmber,
    background       = DarkBackground,
    surface          = DarkSurface,
    surfaceVariant   = DarkSurface2,
    onBackground     = OnDarkPrimary,
    onSurface        = OnDarkPrimary,
    onSurfaceVariant = OnDarkSecondary,
    error            = WasteRed,
    onError          = OnDarkPrimary
)

// ── Kashta-Kala (Project 62) — Warm Wood amber dark theme ─────────────────
private val KashtaKalaDarkColorScheme = darkColorScheme(
    primary          = CarpentryAmber,
    onPrimary        = DarkBackground,
    primaryContainer = WoodBrownDark,
    onPrimaryContainer = OnDarkPrimary,
    secondary        = WoodBrown,
    onSecondary      = DarkBackground,
    tertiary         = EcoGreen,
    background       = DarkBackground,
    surface          = DarkSurface,
    surfaceVariant   = DarkSurface2,
    onBackground     = OnDarkPrimary,
    onSurface        = OnDarkPrimary,
    onSurfaceVariant = OnDarkSecondary,
    error            = WasteRed,
    onError          = OnDarkPrimary
)

// ── App-level theme wrappers ───────────────────────────────────────────────

@Composable
fun ParyavaranTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ParyavaranDarkColorScheme,
        typography  = MindMatrixTypography,
        content     = content
    )
}

@Composable
fun KashtaKalaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KashtaKalaDarkColorScheme,
        typography  = MindMatrixTypography,
        content     = content
    )
}
