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
    accentContent = Color(0xFF121212),
    badgeBg = Color.Transparent,
    badgeText = DarkTextSecondary,
    keyBg = DarkKeyBg,
    keyBorder = Color.Transparent,
    keyText = DarkTextPrimary,
    backspaceKeyBg = DarkKeyActionBg,
    backspaceKeyText = DarkAmberAccent,
    clearKeyBg = DarkDangerBg,
    clearKeyText = DarkDangerText,
    deleteIconTint = DarkDangerText,
    winBg = SharedWinBg,
    winBorder = SharedWinBorder,
    winText = SharedWinText,
    tieBg = SharedTieBg,
    tieBorder = SharedTieBorder,
    tieText = SharedTieText
)

val LightAppColors = AppColors(
    background = LightBg,
    cardBg = LightCardBg,
    cardBorder = LightCardBorder,
    inputBg = LightInputBg,
    inputActiveBg = LightInputActiveBg,
    inputActiveBorder = LightInputActiveBorder,
    primaryText = LightTextPrimary,
    secondaryText = LightTextSecondary,
    accent = LightMintAccent,
    accentContent = Color.White,
    badgeBg = Color.Transparent,
    badgeText = LightTextSecondary,
    keyBg = LightKeyBg,
    keyBorder = Color(0xFFD0E6F7),
    keyText = LightMintAccent,
    backspaceKeyBg = LightKeyActionBg,
    backspaceKeyText = LightKeyActionText,
    clearKeyBg = LightDangerBg,
    clearKeyText = LightDangerText,
    deleteIconTint = LightDangerText,
    winBg = SharedWinBg,
    winBorder = SharedWinBorder,
    winText = SharedWinText,
    tieBg = SharedTieBg,
    tieBorder = SharedTieBorder,
    tieText = SharedTieText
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