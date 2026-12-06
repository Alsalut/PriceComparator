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
    val isMonoPink: Boolean,
    val background: Color,
    val cardBg: Color,
    val cardBorder: Color,
    val keypadBlockBg: Color,
    val keypadHighlight: Color,
    val inputBg: Color,
    val inputActiveBg: Color,
    val inputActiveBorder: Color,
    val inputWinBg: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val headerText: Color,
    val accent: Color,
    val accentContent: Color,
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
    val bannerWinText: Color,
    val tieBg: Color,
    val tieBorder: Color,
    val tieText: Color
)

val MonoPinkAppColors = AppColors(
    isMonoPink = true,
    background = CasioPinkBg,
    cardBg = CasioPinkCardBg,
    cardBorder = CasioPinkCardBorder,
    keypadBlockBg = CasioKeypadBlockBg,
    keypadHighlight = CasioKeypadHighlight,
    inputBg = CasioLcdBg,
    inputActiveBg = CasioLcdActiveBg,
    inputActiveBorder = CasioLcdActiveBorder,
    inputWinBg = CasioLcdWinBg,
    primaryText = CasioTextOnLcd,
    secondaryText = CasioTextSecondary,
    headerText = CasioTextOnBody,
    accent = CasioKeyNextBg,
    accentContent = Color.White,
    keyBg = CasioKeyDigitBg,
    keyBorder = CasioKeyDigitBorder,
    keyText = Color.White,
    backspaceKeyBg = CasioKeyBackspaceBg,
    backspaceKeyText = Color.White,
    clearKeyBg = CasioKeyClearBg,
    clearKeyText = Color.White,
    deleteIconTint = Color.White,
    winBg = CasioPinkCardBg,
    winBorder = CasioPinkCardBorder,
    winText = Color.White,
    bannerWinText = CasioBannerWinText,
    tieBg = CasioPinkCardBg,
    tieBorder = CasioPinkCardBorder,
    tieText = CasioBannerWinText
)

val LightAppColors = AppColors(
    isMonoPink = false,
    background = LightBg,
    cardBg = LightCardBg,
    cardBorder = LightCardBorder,
    keypadBlockBg = Color(0xFFEBEEF2),
    keypadHighlight = Color.White,
    inputBg = LightInputBg,
    inputActiveBg = LightInputActiveBg,
    inputActiveBorder = LightInputActiveBorder,
    inputWinBg = SharedWinBg,
    primaryText = LightTextPrimary,
    secondaryText = LightTextSecondary,
    headerText = LightTextPrimary,
    accent = LightMintAccent,
    accentContent = Color.White,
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
    bannerWinText = SharedWinText,
    tieBg = SharedTieBg,
    tieBorder = SharedTieBorder,
    tieText = SharedTieText
)

val LocalAppColors = staticCompositionLocalOf { MonoPinkAppColors }

@Composable
fun PriceComparatorTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val appColors = if (darkTheme) MonoPinkAppColors else LightAppColors
    val materialScheme = if (darkTheme) {
        darkColorScheme(
            background = CasioPinkBg,
            surface = CasioPinkCardBg,
            primary = Color.White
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