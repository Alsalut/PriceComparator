package com.example.pricecomparator

import android.view.HapticFeedbackConstants
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PriceComparatorScreen() {
    // 1. СОСТОЯНИЯ (Память экрана).
    // remember { mutableStateOf("") } заставляет Compose следить за переменной:
    // как только её значение меняется, интерфейс автоматически перерисовывается.
    var qty1 by remember { mutableStateOf("") }     // Поле 1: Количество товара 1
    var price1 by remember { mutableStateOf("") }   // Поле 2: Стоимость товара 1
    var qty2 by remember { mutableStateOf("") }     // Поле 3: Количество товара 2
    var price2 by remember { mutableStateOf("") }   // Поле 4: Стоимость товара 2

    // Номер активного (выделенного рамкой) поля: от 1 до 4. При старте выбрано поле 1.
    var activeField by remember { mutableIntStateOf(1) }

    // Получаем доступ к системному View, чтобы вызывать виброотклик при нажатиях
    val view = LocalView.current

    // 2. РАСЧЁТ РЕЗУЛЬТАТА.
    // При каждом изменении любого из 4 полей автоматически вызывается наш калькулятор.
    val result = calculateComparison(qty1, price1, qty2, price2)

    // Плавная анимация смены цвета карточек (переход от белого к зелёному или голубому)
    val card1Color by animateColorAsState(targetValue = result.card1Color, label = "card1Color")
    val card2Color by animateColorAsState(targetValue = result.card2Color, label = "card2Color")

    // 3. ВСПОМОГАТЕЛЬНЫЕ ФУНКЦИИ ДЛЯ РАБОТЫ С ПОЛЯМИ.

    // Возвращает текст из поля по его номеру (1..4)
    fun getValueByIndex(index: Int): String = when (index) {
        1 -> qty1
        2 -> price1
        3 -> qty2
        else -> price2
    }

    // Записывает новый текст в текущее активное поле
    fun setCurrentValue(newValue: String) {
        when (activeField) {
            1 -> qty1 = newValue
            2 -> price1 = newValue
            3 -> qty2 = newValue
            4 -> price2 = newValue
        }
    }

    // "Умный фокус": ищет следующее пустое поле по кругу и переводит рамку на него.
    // Если все остальные поля уже заполнены — оставляет рамку на месте.
    fun moveFocusToNextEmpty() {
        val order = when (activeField) {
            1 -> listOf(2, 3, 4)
            2 -> listOf(3, 4, 1)
            3 -> listOf(4, 1, 2)
            else -> listOf(1, 2, 3)
        }
        // firstOrNull находит первый номер поля из списка, у которого текст пустой
        val nextEmpty = order.firstOrNull { index -> getValueByIndex(index).isEmpty() }
        if (nextEmpty != null) {
            activeField = nextEmpty
        }
    }

    // Главный обработчик нажатий на нашу кастомную клавиатуру
    fun onKeyPress(key: String) {
        // Лёгкая вибрация клавиши
        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
        val current = getValueByIndex(activeField)

        when (key) {
            "C" -> {
                // Полная очистка всех полей и возврат курсора в самое первое поле
                qty1 = ""
                price1 = ""
                qty2 = ""
                price2 = ""
                activeField = 1
            }
            "⌫" -> {
                // Удаляем один последний символ (dropLast(1))
                if (current.isNotEmpty()) {
                    setCurrentValue(current.dropLast(1))
                }
            }
            "→" -> {
                // Ручной переход к следующему полю по кругу: 1 -> 2 -> 3 -> 4 -> 1
                activeField = if (activeField < 4) activeField + 1 else 1
            }
            "." -> {
                // Ставим точку только если её ещё нет в текущем числе
                if (!current.contains(".")) {
                    // Если поле пустое, сразу подставляем "0.", иначе добавляем "." в конец
                    val updated = if (current.isEmpty()) "0." else "$current."
                    setCurrentValue(updated)
                }
            }
            else -> {
                // Нажата цифра от "0" до "9"
                // Ограничиваем ввод 8 символами, чтобы цифры не вылезли за пределы рамки
                if (current.length < 8) {
                    // Защита от чисел вида "05": если в поле стоит одинокий "0", заменяем его новой цифрой
                    val updated = if (current == "0") key else current + key
                    setCurrentValue(updated)

                    // Логика авто-перехода после двух цифр после точки:
                    if (updated.contains(".")) {
                        val parts = updated.split(".") // Делим число на [до точки, после точки]
                        // Если после точки накопилось ровно 2 символа — автоматически прыгаем дальше!
                        if (parts.size == 2 && parts[1].length == 2) {
                            moveFocusToNextEmpty()
                        }
                    }
                }
            }
        }
    }

    // 4. СБОРКА ЭКРАНА (Верстка).
    Column(
        modifier = Modifier
            .fillMaxSize()                      // Занять весь экран телефона
            .background(Color(0xFFF5F5F5))      // Светлый нейтральный фон под карточками
            .systemBarsPadding()                // Отступы от верхней шторки и нижней панели навигации
            .padding(10.dp),                    // Внешние отступы от краёв экрана
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // Верхняя карточка ("Товар 1") — занимает 1 долю высоты
        ProductCard(
            modifier = Modifier.weight(1f),
            title = "Товар 1",
            backgroundColor = card1Color,
            borderColor = result.card1Border,
            quantity = qty1,
            price = price1,
            isQtyActive = (activeField == 1),
            isPriceActive = (activeField == 2),
            onQtyClick = { activeField = 1 },
            onPriceClick = { activeField = 2 },
            onClearCardClick = {
                view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                qty1 = ""
                price1 = ""
                activeField = 1
            },
            unitPriceText = result.unitText1
        )

        // Средняя полоса с итоговым результатом ("Выгода X%" или "Цена одинаковая")
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(32.dp),
            contentAlignment = Alignment.Center
        ) {
            if (result.bannerText.isNotEmpty()) {
                Text(
                    text = result.bannerText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = result.bannerColor
                )
            }
        }

        // Нижняя карточка ("Товар 2") — занимает 1 долю высоты
        ProductCard(
            modifier = Modifier.weight(1f),
            title = "Товар 2",
            backgroundColor = card2Color,
            borderColor = result.card2Border,
            quantity = qty2,
            price = price2,
            isQtyActive = (activeField == 3),
            isPriceActive = (activeField == 4),
            onQtyClick = { activeField = 3 },
            onPriceClick = { activeField = 4 },
            onClearCardClick = {
                view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                qty2 = ""
                price2 = ""
                activeField = 3
            },
            unitPriceText = result.unitText2
        )

        // Панель клавиатуры внизу — занимает 1.25 доли высоты (чуть выше каждой карточки)
        CustomKeyboard(
            modifier = Modifier.weight(1.25f),
            onKeyClick = { key -> onKeyPress(key) }
        )
    }
}