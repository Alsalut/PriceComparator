package com.example.pricecomparator

import androidx.compose.ui.graphics.Color
import com.example.pricecomparator.ui.theme.AppColors
import java.util.Locale
import kotlin.math.roundToInt

data class ComparisonResult(
    val unitText1: String = "",
    val unitText2: String = "",
    val card1Color: Color,
    val card2Color: Color,
    val card1Border: Color,
    val card2Border: Color,
    val isCard1DisplayGreen: Boolean = false,
    val isCard2DisplayGreen: Boolean = false,
    val bannerText: String = "Или",
    val bannerColor: Color
)

fun calculateComparison(
    qty1: String,
    price1: String,
    qty2: String,
    price2: String,
    colors: AppColors
): ComparisonResult {
    val q1 = qty1.toDoubleOrNull()
    val p1 = price1.toDoubleOrNull()
    val q2 = qty2.toDoubleOrNull()
    val p2 = price2.toDoubleOrNull()

    val unitPrice1 = if (q1 != null && p1 != null && q1 > 0.0 && p1 > 0.0) p1 / q1 else null
    val unitPrice2 = if (q2 != null && p2 != null && q2 > 0.0 && p2 > 0.0) p2 / q2 else null

    val unitText1 =
        if (unitPrice1 != null) String.format(Locale.US, "%.2f ₽ / за ед.", unitPrice1) else ""
    val unitText2 =
        if (unitPrice2 != null) String.format(Locale.US, "%.2f ₽ / за ед.", unitPrice2) else ""

    var card1Bg = colors.cardBg
    var card2Bg = colors.cardBg
    var card1Bdr = colors.cardBorder
    var card2Bdr = colors.cardBorder
    var display1Green = false
    var display2Green = false
    var bannerText = "Или"
    var bannerColor = colors.secondaryText

    if (unitPrice1 != null && unitPrice2 != null) {
        val cents1 = (unitPrice1 * 100.0).roundToInt()
        val cents2 = (unitPrice2 * 100.0).roundToInt()

        if (cents1 == cents2) {
            if (colors.isMonoPink) {
                // В розовой теме карточки остаются розовыми, а оба дисплея становятся светло-зелёными
                display1Green = true
                display2Green = true
                bannerText = "Стоимость одинаковая"
                bannerColor = colors.bannerWinText
            } else {
                card1Bg = colors.tieBg
                card2Bg = colors.tieBg
                card1Bdr = colors.tieBorder
                card2Bdr = colors.tieBorder
                bannerText = "Стоимость одинаковая"
                bannerColor = colors.tieText
            }
        } else if (unitPrice1 < unitPrice2) {
            if (colors.isMonoPink) {
                display1Green = true
            } else {
                card1Bg = colors.winBg
                card1Bdr = colors.winBorder
            }
            val diff = ((unitPrice2 - unitPrice1) / unitPrice2 * 100).roundToInt()
            bannerText = if (diff > 0) "Выгода $diff%" else "Выгода <1%"
            bannerColor = colors.bannerWinText
        } else {
            if (colors.isMonoPink) {
                display2Green = true
            } else {
                card2Bg = colors.winBg
                card2Bdr = colors.winBorder
            }
            val diff = ((unitPrice1 - unitPrice2) / unitPrice1 * 100).roundToInt()
            bannerText = if (diff > 0) "Выгода $diff%" else "Выгода <1%"
            bannerColor = colors.bannerWinText
        }
    }

    return ComparisonResult(
        unitText1 = unitText1,
        unitText2 = unitText2,
        card1Color = card1Bg,
        card2Color = card2Bg,
        card1Border = card1Bdr,
        card2Border = card2Bdr,
        isCard1DisplayGreen = display1Green,
        isCard2DisplayGreen = display2Green,
        bannerText = bannerText,
        bannerColor = bannerColor
    )
}