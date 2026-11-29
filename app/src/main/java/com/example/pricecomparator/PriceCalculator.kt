package com.example.pricecomparator

import androidx.compose.ui.graphics.Color
import com.example.pricecomparator.ui.theme.BlueBackground
import com.example.pricecomparator.ui.theme.GreenBackground
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

// data class — это специальный класс в Kotlin для удобного хранения набора данных.
// Здесь мы складываем в одну "коробочку" всё, что посчитал калькулятор для экрана.
data class ComparisonResult(
    val unitText1: String = "",                       // Текст цены за единицу для Товара 1
    val unitText2: String = "",                       // Текст цены за единицу для Товара 2
    val card1Color: Color = Color.White,              // Цвет фона карточки 1
    val card2Color: Color = Color.White,              // Цвет фона карточки 2
    val card1Border: Color = Color(0xFFE5E7EB),       // Цвет рамки карточки 1
    val card2Border: Color = Color(0xFFE5E7EB),       // Цвет рамки карточки 2
    val bannerText: String = "",                      // Текст посередине ("Выгода X%" или "Цена одинаковая")
    val bannerColor: Color = Color(0xFF16A34A)        // Цвет текста посередине
)

// Главная функция расчёта. Она не зависит от кнопок и экрана —
// просто принимает 4 строки с текстом и возвращает готовый ComparisonResult.
fun calculateComparison(
    qty1: String,
    price1: String,
    qty2: String,
    price2: String
): ComparisonResult {
    // Безопасно переводим текст в дробные числа (Double).
    // Если строка пустая или содержит только точку ".", toDoubleOrNull() вернёт null (пустоту),
    // и программа не упадёт с ошибкой.
    val q1 = qty1.toDoubleOrNull()
    val p1 = price1.toDoubleOrNull()
    val q2 = qty2.toDoubleOrNull()
    val p2 = price2.toDoubleOrNull()

    // Считаем цену за 1 единицу для первого товара.
    // Проверяем, что оба числа введены (не null) и больше нуля (защита от деления на ноль!).
    val unitPrice1 = if (q1 != null && p1 != null && q1 > 0.0 && p1 > 0.0) p1 / q1 else null

    // То же самое для второго товара
    val unitPrice2 = if (q2 != null && p2 != null && q2 > 0.0 && p2 > 0.0) p2 / q2 else null

    // Форматируем числа в красивую строку с двумя знаками после точки (например, "103.16 ₽ / ед.").
    // Locale.US гарантирует, что разделителем будет точка, а не запятая.
    val unitText1 = if (unitPrice1 != null) String.format(Locale.US, "%.2f ₽ / ед.", unitPrice1) else ""
    val unitText2 = if (unitPrice2 != null) String.format(Locale.US, "%.2f ₽ / ед.", unitPrice2) else ""

    // Подготавливаем цвета для разных исходов сравнения (используем цвета из нашей темы)
    val greenBorder = Color(0xFF4ADE80)
    val blueBorder = Color(0xFF38BDF8)
    val defaultBg = Color.White
    val defaultBorder = Color(0xFFE5E7EB)

    // Переменные (var), в которые мы запишем итоговые цвета (по умолчанию — нейтральные белые)
    var card1Bg = defaultBg
    var card2Bg = defaultBg
    var card1Bdr = defaultBorder
    var card2Bdr = defaultBorder
    var bannerText = ""
    var bannerColor = Color(0xFF16A34A)

    // Сравниваем товары ТОЛЬКО тогда, когда посчитаны обе карточки
    if (unitPrice1 != null && unitPrice2 != null) {
        // abs(...) вычисляет модуль разницы. В компьютерах дробные числа хранятся с микропогрешностью,
        // поэтому вместо строгого "==" проверяем, что разница меньше 0.0001.
        if (abs(unitPrice1 - unitPrice2) < 0.0001) {
            // Случай 1: Цены одинаковые (ничья) -> красим обе карточки в голубой
            card1Bg = BlueBackground
            card2Bg = BlueBackground
            card1Bdr = blueBorder
            card2Bdr = blueBorder
            bannerText = "Цена одинаковая"
            bannerColor = Color(0xFF0284C7)
        } else if (unitPrice1 < unitPrice2) {
            // Случай 2: Выгоднее Товар 1 -> красим первую карточку в зелёный
            card1Bg = GreenBackground
            card1Bdr = greenBorder
            // Вычисляем, на сколько процентов первый товар дешевле второго, и округляем до целого
            val diff = ((unitPrice2 - unitPrice1) / unitPrice2 * 100).roundToInt()
            bannerText = if (diff > 0) "Выгода $diff%" else "Выгода <1%"
            bannerColor = Color(0xFF16A34A)
        } else {
            // Случай 3: Выгоднее Товар 2 -> красим вторую карточку в зелёный
            card2Bg = GreenBackground
            card2Bdr = greenBorder
            val diff = ((unitPrice1 - unitPrice2) / unitPrice1 * 100).roundToInt()
            bannerText = if (diff > 0) "Выгода $diff%" else "Выгода <1%"
            bannerColor = Color(0xFF16A34A)
        }
    }

    // Возвращаем упакованный результат обратно на экран
    return ComparisonResult(
        unitText1 = unitText1,
        unitText2 = unitText2,
        card1Color = card1Bg,
        card2Color = card2Bg,
        card1Border = card1Bdr,
        card2Border = card2Bdr,
        bannerText = bannerText,
        bannerColor = bannerColor
    )
}