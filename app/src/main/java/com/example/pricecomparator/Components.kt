package com.example.pricecomparator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pricecomparator.ui.theme.*

// @Composable означает, что эта функция рисует элемент интерфейса.
// ProductCard — это карточка одного товара ("Товар 1" или "Товар 2").
@Composable
fun ProductCard(
    modifier: Modifier = Modifier,          // Настройки размеров и отступов, переданные снаружи
    title: String,                          // Заголовок ("Товар 1")
    backgroundColor: Color,                 // Текущий цвет фона (белый, зелёный или голубой)
    borderColor: Color = Color(0xFFE5E7EB), // Цвет рамки карточки
    quantity: String,                       // Введённое количество
    price: String,                          // Введённая стоимость
    isQtyActive: Boolean,                   // Выбрано ли сейчас поле "Количество"?
    isPriceActive: Boolean,                 // Выбрано ли сейчас поле "Стоимость"?
    onQtyClick: () -> Unit,                 // Действие при нажатии на поле "Количество"
    onPriceClick: () -> Unit,               // Действие при нажатии на поле "Стоимость"
    onClearCardClick: () -> Unit,           // Действие при нажатии на кнопку корзины
    unitPriceText: String                   // Строка с ценой за единицу (например, "102.00 ₽ / ед.")
) {
    // Column располагает элементы внутри карточки друг под другом (вертикально)
    Column(
        modifier = modifier
            .fillMaxWidth() // Растянуть на всю ширину экрана
            .background(backgroundColor, shape = RoundedCornerShape(18.dp)) // Скруглённый фон
            .border(1.5.dp, borderColor, shape = RoundedCornerShape(18.dp)) // Скруглённая рамка
            .padding(horizontal = 14.dp, vertical = 8.dp), // Внутренние отступы от краёв карточки
        verticalArrangement = Arrangement.SpaceBetween // Равномерно распределить строки по высоте
    ) {
        // 1. Заголовок карточки
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B7280)
        )

        // 2. Строка ввода "Количество"
        InputRow(
            label = "Количество",
            value = quantity,
            isActive = isQtyActive,
            onClick = onQtyClick
        )

        // 3. Строка ввода "Стоимость"
        InputRow(
            label = "Стоимость",
            value = price,
            isActive = isPriceActive,
            onClick = onPriceClick
        )

        // 4. Нижняя строка: цена за единицу слева + кнопка корзины справа
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween, // Разнести элементы по краям
            verticalAlignment = Alignment.CenterVertically      // Выровнять по центру по вертикали
        ) {
            Text(
                text = unitPriceText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937)
            )
            // Кнопка очистки только этой карточки
            Button(
                onClick = onClearCardClick,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PinkBackground,
                    contentColor = RedText
                )
            ) {
                // Векторная иконка мусорного ведра
                Icon(
                    imageVector = Icons.Outlined.Delete,
                    contentDescription = "Очистить товар",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

// InputRow — одна строка с подписью слева и прямоугольным полем для цифр справа.
@Composable
fun InputRow(
    label: String,
    value: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    // Если поле сейчас выбрано (isActive == true), делаем рамку голубой и толстой
    val borderColor = if (isActive) BlueText else Color(0xFFD1D5DB)
    val borderWidth = if (isActive) 2.5.dp else 1.5.dp
    val boxBackground = if (isActive) BlueBackground else Color(0xFFFAFAFA)

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 19.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151)
        )
        // Box — прямоугольный контейнер-рамка для отображения введённого числа
        Box(
            modifier = Modifier
                .width(160.dp)
                .height(44.dp)
                .background(boxBackground, RoundedCornerShape(10.dp))
                .border(borderWidth, borderColor, RoundedCornerShape(10.dp))
                .clickable { onClick() } // Делаем рамку кликабельной
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.CenterEnd // Прижимаем цифры к правому краю (как в калькуляторе)
        ) {
            Text(
                text = value,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF111827)
            )
        }
    }
}

// CustomKeyboard — наша статичная пастельная клавиатура в нижней части экрана.
@Composable
fun CustomKeyboard(
    modifier: Modifier = Modifier,
    onKeyClick: (String) -> Unit // Функция, которой клавиатура сообщает, какая клавиша нажата
) {
    // Двумерный список (таблица 4 строки на 4 столбца), задающий расположение кнопок
    val buttons = listOf(
        listOf("7", "8", "9", "⌫"),
        listOf("4", "5", "6", "C"),
        listOf("1", "2", "3", ""), // Пустая строка "" создаёт пустое место справа
        listOf("0", ".", "→")
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp) // Зазор 8.dp между рядами кнопок
    ) {
        // Проходим циклом по каждой строке кнопок
        for (row in buttons) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f), // Все 4 ряда занимают одинаковую высоту
                horizontalArrangement = Arrangement.spacedBy(8.dp) // Зазор 8.dp между кнопками в ряду
            ) {
                // Проходим циклом по каждой кнопке в строке
                for (btnText in row) {
                    if (btnText.isNotEmpty()) {
                        val isNextButton = (btnText == "→")
                        // Кнопка "Далее" получает вес 2f (в два раза шире обычной кнопки 1f)
                        val btnWeight = if (isNextButton) 2f else 1f

                        // Подбираем пару цветов (фон кнопки и цвет текста) в зависимости от символа
                        val (bgColor, txtColor) = when (btnText) {
                            "⌫" -> OrangeBackground to YellowText
                            "C" -> PinkBackground to RedText
                            "→" -> GreenBackground to GreenText
                            else -> BlueBackground to BlueText
                        }

                        Button(
                            onClick = { onKeyClick(btnText) }, // Передаём нажатый символ наверх
                            modifier = Modifier
                                .weight(btnWeight)
                                .fillMaxHeight(),
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(0.dp), // Убираем внутренние отступы, чтобы стрелка не обрезалась
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = bgColor,
                                contentColor = txtColor
                            )
                        ) {
                            if (isNextButton) {
                                // Для кнопки "Далее" рисуем крупную векторную стрелку
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Далее",
                                    modifier = Modifier.size(36.dp)
                                )
                            } else {
                                // Для остальных кнопок рисуем текст
                                Text(
                                    text = btnText,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    } else {
                        // Невидимая распорка шириной в 1 кнопку, чтобы ряд "1 2 3" не растягивался
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}