package com.example.personoha.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PersonohaColorScheme = darkColorScheme(
    primary = LuxuryGold,
    onPrimary = DeepEmerald,
    primaryContainer = CardEmeraldElevated,
    onPrimaryContainer = LightGold,
    secondary = MintAccent,
    onSecondary = DarkestEmerald,
    secondaryContainer = DarkForest,
    onSecondaryContainer = MintSoft,
    tertiary = LightGold,
    onTertiary = DeepEmerald,
    background = DeepEmerald,
    onBackground = WarmIvory,
    surface = CardEmerald,
    onSurface = WarmIvory,
    surfaceVariant = CardEmeraldDeep,
    onSurfaceVariant = SoftSage,
    outline = GoldBorder,
    outlineVariant = TrackEmerald,
    error = SoftRose,
    onError = DarkestEmerald
)

@Composable
fun PersonohaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PersonohaColorScheme,
        typography = Typography,
        content = content
    )
}
