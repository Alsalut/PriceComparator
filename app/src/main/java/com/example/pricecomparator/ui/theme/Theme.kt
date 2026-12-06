package com.example.pricecomparator.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AppColors(
    val background: Color,
    val cardBg: Color,
    val cardBorder: Color,
    val inputBg: Color,
    val inputActiveBg: Color,
    val inputActiveBorder: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val accent: Color,
    val accentContent: Color,
    val badgeBg: Color,
    val badgeText: Color,
    val keyBg: Color,
    val keyBorder: Color,
    val keyText: Color,
    val backspaceKeyBg: Color,
    val backspaceKeyText: Color,
    val clearKeyBg: Color,
    val clearKeyText: Color,
    val deleteIconTint: Color,
    val winBg: Color,
    val winBorder: Color,
    val winText: Color,
    val tieBg: Color,
    val tieBorder: Color,
    val tieText: Color
)

val DarkAppColors = AppColors(
    background = DarkBg,
    cardBg = DarkCardBg,
    cardBorder = DarkCardBorder,
    inputBg = DarkInputBg,
    inputActiveBg = DarkInputActiveBg,
    inputActiveBorder = DarkAmberAccent,
    primaryText = DarkTextPrimary,
    secondaryText = DarkTextSecondary,
    accent = DarkAmberAccent,
    accentContent = Color(0xFF111315),
    badgeBg = Color(0xFF262B33),
    badgeText = DarkAmberAccent,
    keyBg = DarkKeyBg,
    keyBorder = Color(0xFF2E333B),
    keyText = DarkTextPrimary,
    backspaceKeyBg = DarkKeyActionBg,
    backspaceKeyText = DarkTextPrimary,
    clearKeyBg = DarkDangerBg,
    clearKeyText = DarkDangerText,
    deleteIconTint = DarkTextSecondary,
    winBg = DarkWinBg,
    winBorder = DarkWinBorder,
    winText = DarkWinText,
    tieBg = DarkTieBg,
    tieBorder = DarkTieBorder,
    tieText = DarkTieText
)

val LightAppColors = AppColors(
    background = LightBg,
    cardBg = LightCardBg,
    cardBorder = LightCardBorder,
    inputBg = LightInputBg,
    inputActiveBg = LightInputActiveBg,
    inputActiveBorder = LightMintAccent,
    primaryText = LightTextPrimary,
    secondaryText = LightTextSecondary,
    accent = LightMintAccent,
    accentContent = Color.White,
    badgeBg = Color(0xFFEAF5F3),
    badgeText = Color(0xFF1F7A6E),
    keyBg = LightKeyBg,
    keyBorder = LightCardBorder,
    keyText = LightTextPrimary,
    backspaceKeyBg = LightKeyActionBg,
    backspaceKeyText = LightTextPrimary,
    clearKeyBg = LightDangerBg,
    clearKeyText = LightDangerText,
    deleteIconTint = LightTextSecondary,
    winBg = LightWinBg,
    winBorder = LightWinBorder,
    winText = LightWinText,
    tieBg = LightTieBg,
    tieBorder = LightTieBorder,
    tieText = LightTieText
)

val LocalAppColors = staticCompositionLocalOf { DarkAppColors }

@Composable
fun PriceComparatorTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val appColors = if (darkTheme) DarkAppColors else LightAppColors
    val materialScheme = if (darkTheme) {
        darkColorScheme(
            background = DarkBg,
            surface = DarkCardBg,
            primary = DarkAmberAccent
        )
    } else {
        lightColorScheme(
            background = LightBg,
            surface = LightCardBg,
            primary = LightMintAccent
        )
    }

    CompositionLocalProvider(LocalAppColors provides appColors) {
        MaterialTheme(
            colorScheme = materialScheme,
            typography = Typography,
            content = content
        )
    }
}