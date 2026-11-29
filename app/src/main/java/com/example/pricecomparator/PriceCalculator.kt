package com.example.pricecomparator

// Вся математика и цвета результата

import androidx.compose.ui.graphics.Color
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

// Коробочка со всеми результатами расчётов для экрана
data class ComparisonResult(
    val unitText1: String = "",
    val unitText2: String = "",
    val card1Color: Color = Color.White,
    val card2Color: Color = Color.White,
    val bannerText: String = "",
    val bannerColor: Color = Color(0xFF2E7D32)
)

// Функция-калькулятор: принимает 4 строки, возвращает готовый результат
fun calculateComparison(
    qty1: String,
    price1: String,
    qty2: String,
    price2: String
): ComparisonResult {
    val q1 = qty1.toDoubleOrNull()
    val p1 = price1.toDoubleOrNull()
    val q2 = qty2.toDoubleOrNull()
    val p2 = price2.toDoubleOrNull()

    val unitPrice1 = if (q1 != null && p1 != null && q1 > 0.0 && p1 > 0.0) p1 / q1 else null
    val unitPrice2 = if (q2 != null && p2 != null && q2 > 0.0 && p2 > 0.0) p2 / q2 else null

    val unitText1 = if (unitPrice1 != null) String.format(Locale.US, "%.2f ₽ / ед.", unitPrice1) else ""
    val unitText2 = if (unitPrice2 != null) String.format(Locale.US, "%.2f ₽ / ед.", unitPrice2) else ""

    val greenBg = Color(0xFFD7F5DC)
    val blueBg = Color(0xFFD6EEFF)
    val defaultBg = Color.White

    var card1Bg = defaultBg
    var card2Bg = defaultBg
    var bannerText = ""
    var bannerColor = Color(0xFF2E7D32)

    if (unitPrice1 != null && unitPrice2 != null) {
        if (abs(unitPrice1 - unitPrice2) < 0.0001) {
            card1Bg = blueBg
            card2Bg = blueBg
            bannerText = "Цена одинаковая"
            bannerColor = Color(0xFF0277BD)
        } else if (unitPrice1 < unitPrice2) {
            card1Bg = greenBg
            val diff = ((unitPrice2 - unitPrice1) / unitPrice2 * 100).roundToInt()
            bannerText = if (diff > 0) "Выгода $diff%" else "Выгода <1%"
            bannerColor = Color(0xFF2E7D32)
        } else {
            card2Bg = greenBg
            val diff = ((unitPrice1 - unitPrice2) / unitPrice1 * 100).roundToInt()
            bannerText = if (diff > 0) "Выгода $diff%" else "Выгода <1%"
            bannerColor = Color(0xFF2E7D32)
        }
    }

    return ComparisonResult(
        unitText1 = unitText1,
        unitText2 = unitText2,
        card1Color = card1Bg,
        card2Color = card2Bg,
        bannerText = bannerText,
        bannerColor = bannerColor
    )
}