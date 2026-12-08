package com.example.integradora.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    background = BackgroundDark,
    surface = SurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    primary = PrimaryGreen,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = SecondaryOrange,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = TertiaryCream,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerDark,
    onBackground = OnBackgroundCream,
    onSurface = OnBackgroundCream,
    onSurfaceVariant = OnSurfaceVariantLila,
    onPrimary = OnPrimaryDark,
    onSecondary = OnPrimaryDark,
    onTertiary = OnPrimaryDark,
    error = ErrorRed,
    outline = OutlineGold,
    outlineVariant = OutlineGold,
)

private val LightColorScheme = lightColorScheme(
    background = BackgroundLight,
    surface = SurfaceLight,
    surfaceVariant = SurfaceVariantLight,
    primary = PrimaryGreenLight,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    secondary = SecondaryOrangeLight,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryCreamLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight,
    onBackground = OnBackgroundDarkText,
    onSurface = OnBackgroundDarkText,
    onSurfaceVariant = OnSurfaceVariantDarkLila,
    onPrimary = OnPrimaryLightText,
    onSecondary = OnPrimaryLightText,
    onTertiary = OnPrimaryLightText,
    error = ErrorRedLight,
    outline = OutlineGoldLight,
    outlineVariant = OutlineGoldLight,
)

@Composable
fun IntegradoraTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
