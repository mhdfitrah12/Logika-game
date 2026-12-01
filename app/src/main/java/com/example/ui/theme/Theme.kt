package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkAcademiaColorScheme = darkColorScheme(
    primary = AntiqueGold,
    onPrimary = CharcoalBlack,
    primaryContainer = DeepSlate,
    onPrimaryContainer = SoftGold,
    secondary = Burgundy,
    onSecondary = IvoryWhite,
    secondaryContainer = BurgundySurface,
    onSecondaryContainer = IvoryWhite,
    tertiary = EmeraldLogic,
    onTertiary = IvoryWhite,
    tertiaryContainer = EmeraldSurface,
    onTertiaryContainer = IvoryWhite,
    background = DarkNavy,
    onBackground = IvoryWhite,
    surface = MidnightBlue,
    onSurface = IvoryWhite,
    surfaceVariant = DeepSlate,
    onSurfaceVariant = ParchmentMuted,
    outline = OutlineGoldMuted,
    outlineVariant = DeepSlate,
    error = WarningCoral,
    onError = CharcoalBlack
)

val LogicAdventureShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun LogicAdventureTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkAcademiaColorScheme,
        typography = LogicAdventureTypography,
        shapes = LogicAdventureShapes,
        content = content
    )
}
