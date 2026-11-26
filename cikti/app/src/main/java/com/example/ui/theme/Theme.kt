package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val MinikTvLightColorScheme = lightColorScheme(
    primary = CherryRed,
    onPrimary = CrispWhite,
    primaryContainer = CherryRedContainer,
    onPrimaryContainer = CherryRedDark,
    secondary = SkyBlue,
    onSecondary = CrispWhite,
    secondaryContainer = SkyBlueContainer,
    onSecondaryContainer = DeepInk,
    tertiary = SunshineYellow,
    onTertiary = DeepInk,
    tertiaryContainer = SunshineYellowContainer,
    onTertiaryContainer = DeepInk,
    background = WarmCream,
    onBackground = DeepInk,
    surface = CrispWhite,
    onSurface = DeepInk,
    surfaceVariant = SoftSurfaceVariant,
    onSurfaceVariant = MutedInk,
    outline = OutlineSoft
)

val MinikTvShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MinikTVTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MinikTvLightColorScheme,
        typography = AppTypography,
        shapes = MinikTvShapes,
        content = content
    )
}
