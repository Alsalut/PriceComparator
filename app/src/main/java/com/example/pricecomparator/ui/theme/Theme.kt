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
    val actionKeyBg: Color,
    val actionKeyText: Color,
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
    actionKeyBg = DarkSurfaceVariant,
    actionKeyText = Color(0xFFE57373),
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
    inputBg = Color(0xFFF9FAFB),
    inputActiveBg = Color(0xFFFFF8E7),
    inputActiveBorder = Color(0xFFD97706),
    primaryText = LightPrimaryText,
    secondaryText = LightSecondaryText,
    accentText = Color(0xFFD97706),
    keyBg = LightSurface,
    keyText = LightPrimaryText,
    actionKeyBg = LightSurfaceVariant,
    actionKeyText = Color(0xFFDC2626),
    nextKeyBg = Color(0xFF1F2937),
    nextKeyText = Color.White,
    deleteIconTint = Color(0xFFDC2626),
    winBg = LightWinBg,
    winBorder = LightWinBorder,
    winText = Color(0xFF15803D),
    tieBg = LightTieBg,
    tieBorder = LightTieBorder,
    tieText = Color(0xFF0369A1)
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
            primary = LightPrimaryText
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