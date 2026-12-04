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
    val accentText: Color,
    val keyBg: Color,
    val keyText: Color,
    val backspaceKeyBg: Color,
    val backspaceKeyText: Color,
    val clearKeyBg: Color,
    val clearKeyText: Color,
    val nextKeyBg: Color,
    val nextKeyText: Color,
    val deleteIconTint: Color,
    val winBg: Color,
    val winBorder: Color,
    val winText: Color,
    val tieBg: Color,
    val tieBorder: Color,
    val tieText: Color
)

val DarkAppColors = AppColors(
    background = DarkBackground,
    cardBg = DarkSurface,
    cardBorder = DarkBorder,
    inputBg = Color(0xFF1C1C1C),
    inputActiveBg = Color(0xFF2E261A),
    inputActiveBorder = DarkAmberText,
    primaryText = DarkAmberText,
    secondaryText = Color(0xFFA3A3A3),
    accentText = DarkAmberText,
    keyBg = DarkSurface,
    keyText = DarkAmberText,
    backspaceKeyBg = DarkSurfaceVariant,
    backspaceKeyText = DarkAmberText,
    clearKeyBg = DarkSurfaceVariant,
    clearKeyText = Color(0xFFE57373),
    nextKeyBg = DarkAmberText,
    nextKeyText = DarkBackground,
    deleteIconTint = Color(0xFFE57373),
    winBg = DarkWinBg,
    winBorder = DarkWinBorder,
    winText = Color(0xFF81C784),
    tieBg = DarkTieBg,
    tieBorder = DarkTieBorder,
    tieText = Color(0xFF64B5F6)
)

val LightAppColors = AppColors(
    background = LightBackground,
    cardBg = LightSurface,
    cardBorder = LightBorder,
    inputBg = Color(0xFFFAFAFA),
    inputActiveBg = BlueBackground,
    inputActiveBorder = BlueText,
    primaryText = LightPrimaryText,
    secondaryText = LightSecondaryText,
    accentText = BlueText,
    keyBg = BlueBackground,
    keyText = BlueText,
    backspaceKeyBg = OrangeBackground,
    backspaceKeyText = YellowText,
    clearKeyBg = PinkBackground,
    clearKeyText = RedText,
    nextKeyBg = GreenBackground,
    nextKeyText = GreenText,
    deleteIconTint = RedText,
    winBg = GreenBackground,
    winBorder = Color(0xFF4ADE80),
    winText = GreenText,
    tieBg = BlueBackground,
    tieBorder = Color(0xFF38BDF8),
    tieText = BlueText
)

val LocalAppColors = staticCompositionLocalOf { DarkAppColors }

@Composable
fun PriceComparatorTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val appColors = if (darkTheme) DarkAppColors else LightAppColors
    val materialScheme = if (darkTheme) {
        darkColorScheme(background = DarkBackground, surface = DarkSurface, primary = DarkAmberText)
    } else {
        lightColorScheme(
            background = LightBackground,
            surface = LightSurface,
            primary = BlueText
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