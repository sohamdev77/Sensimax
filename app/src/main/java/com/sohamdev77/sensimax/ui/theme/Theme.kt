package com.sohamdev77.sensimax.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object SensimaxColors {
    val Obsidian = Color(0xFF0A0D14)
    val SurfaceDark = Color(0xFF111722)
    val CardDark = Color(0xFF172030)
    val CardBorder = Color(0xFF25324A)
    val ElectricCyan = Color(0xFF00E5FF)
    val NeonEmerald = Color(0xFF00E676)
    val AmberGold = Color(0xFFFFB300)
    val CoralAlert = Color(0xFFFF5252)
    val TextPrimary = Color(0xFFF1F5F9)
    val TextSecondary = Color(0xFF94A3B8)
    val TextMuted = Color(0xFF64748B)
}

private val SensimaxDarkColorScheme = darkColorScheme(
    primary = SensimaxColors.ElectricCyan,
    onPrimary = SensimaxColors.Obsidian,
    secondary = SensimaxColors.NeonEmerald,
    onSecondary = SensimaxColors.Obsidian,
    tertiary = SensimaxColors.AmberGold,
    background = SensimaxColors.Obsidian,
    onBackground = SensimaxColors.TextPrimary,
    surface = SensimaxColors.SurfaceDark,
    onSurface = SensimaxColors.TextPrimary,
    surfaceVariant = SensimaxColors.CardDark,
    onSurfaceVariant = SensimaxColors.TextSecondary,
    outline = SensimaxColors.CardBorder,
    error = SensimaxColors.CoralAlert
)

private val SensimaxTypography = Typography(
    headlineLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        letterSpacing = (-0.5).sp,
        color = SensimaxColors.TextPrimary
    ),
    headlineSmall = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        letterSpacing = (-0.2).sp,
        color = SensimaxColors.TextPrimary
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        color = SensimaxColors.TextPrimary
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        color = SensimaxColors.TextSecondary
    ),
    labelMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        letterSpacing = 0.4.sp,
        color = SensimaxColors.TextSecondary
    )
)

@Composable
fun SensimaxTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SensimaxDarkColorScheme,
        typography = SensimaxTypography,
        content = content
    )
}

