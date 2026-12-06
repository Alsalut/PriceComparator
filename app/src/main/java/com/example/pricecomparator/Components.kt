package com.example.pricecomparator

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pricecomparator.ui.theme.LocalAppColors

/**
 * Аккуратная кнопка переключения темы для верхней панели экрана (TopBar)
 */
@Composable
fun ThemeToggleButton(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalAppColors.current
    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(colors.cardBg)
            .border(1.dp, colors.cardBorder, CircleShape)
            .clickable { onToggleTheme() }
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
            contentDescription = if (isDarkTheme) "Светлая тема" else "Тёмная тема",
            tint = colors.accent,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = if (isDarkTheme) "Светлая" else "Тёмная",
            style = MaterialTheme.typography.labelMedium,
            color = colors.primaryText
        )
    }
}

@Composable
fun ProductCard(
    modifier: Modifier = Modifier,
    indexNumber: String,
    backgroundColor: Color,
    borderColor: Color,
    quantity: String,
    price: String,
    isQtyActive: Boolean,
    isPriceActive: Boolean,
    onQtyClick: () -> Unit,
    onPriceClick: () -> Unit,
    onClearCardClick: () -> Unit,
    unitPriceText: String
) {
    val colors = LocalAppColors.current
    val animatedBg by animateColorAsState(targetValue = backgroundColor, label = "cardBg")
    val animatedBorder by animateColorAsState(targetValue = borderColor, label = "cardBorder")

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(animatedBg)
            .border(1.5.dp, animatedBorder, RoundedCornerShape(20.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Верхняя строка: номер слева, справа — бейдж с ценой за единицу и кнопка очистки
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(30.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Вариант $indexNumber",
                style = MaterialTheme.typography.labelMedium,
                color = colors.secondaryText
            )

            Spacer(modifier = Modifier.weight(1f))

            if (unitPriceText.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(colors.badgeBg)
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = unitPriceText,
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.badgeText,
                        maxLines = 1
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
            }

            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .clickable { onClearCardClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.DeleteOutline,
                    contentDescription = "Очистить карточку",
                    tint = colors.deleteIconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Основная область ввода (центрирована по вертикали, поля компактной высоты)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LargeInputBox(
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    value = quantity,
                    placeholder = "Вес / шт",
                    isActive = isQtyActive,
                    onClick = onQtyClick
                )

                Text(
                    text = "за",
                    style = MaterialTheme.typography.bodyLarge,
                    color = colors.secondaryText
                )

                LargeInputBox(
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    value = price,
                    placeholder = "Цена",
                    isActive = isPriceActive,
                    onClick = onPriceClick
                )

                Text(
                    text = "₽",
                    style = MaterialTheme.typography.bodyLarge,
                    color = colors.secondaryText
                )
            }
        }
    }
}

@Composable
fun LargeInputBox(
    modifier: Modifier = Modifier,
    value: String,
    placeholder: String = "",
    isActive: Boolean,
    onClick: () -> Unit
) {
    val colors = LocalAppColors.current
    val borderColor by animateColorAsState(
        targetValue = if (isActive) colors.inputActiveBorder else colors.cardBorder,
        label = "inputBorder"
    )
    val boxBackground by animateColorAsState(
        targetValue = if (isActive) colors.inputActiveBg else colors.inputBg,
        label = "inputBg"
    )
    val borderWidth = if (isActive) 2.dp else 1.dp

    // Автоматически уменьшаем шрифт только если число перестаёт помещаться в строку
    var fontSizeSp by remember(value) { mutableFloatStateOf(26f) }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(boxBackground)
            .border(borderWidth, borderColor, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        if (value.isEmpty()) {
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodyLarge,
                color = colors.secondaryText.copy(alpha = 0.5f),
                maxLines = 1,
                softWrap = false,
                textAlign = TextAlign.End
            )
        } else {
            Text(
                text = value,
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = fontSizeSp.sp,
                    lineHeight = (fontSizeSp + 4f).sp
                ),
                color = colors.primaryText,
                maxLines = 1,
                softWrap = false,
                textAlign = TextAlign.End,
                onTextLayout = { result ->
                    if (result.didOverflowWidth && fontSizeSp > 18f) {
                        fontSizeSp = (fontSizeSp * 0.88f).coerceAtLeast(18f)
                    }
                }
            )
        }
    }
}

@Composable
fun CustomKeyboard(
    modifier: Modifier = Modifier,
    onKeyClick: (String) -> Unit
) {
    val colors = LocalAppColors.current
    val buttons = listOf(
        listOf("7", "8", "9", "⌫"),
        listOf("4", "5", "6", "C"),
        listOf("1", "2", "3", "→"),
        listOf("0", ".")
    )

    // Удобная раскладка 4x4 с крупной кнопкой "Далее" (→) справа внизу
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Первые 2 ряда: 7 8 9 ⌫ и 4 5 6 C
        for (rowIndex in 0..1) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (btnText in buttons[rowIndex]) {
                    KeyboardKey(
                        text = btnText,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        onClick = { onKeyClick(btnText) }
                    )
                }
            }
        }

        // Нижние 2 ряда: слева сетка (1 2 3 / 0 .), справа высокая кнопка "→"
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(2f),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .weight(3f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Ряд 1 2 3
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("1", "2", "3").forEach { digit ->
                        KeyboardKey(
                            text = digit,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            onClick = { onKeyClick(digit) }
                        )
                    }
                }
                // Ряд 0 (широкая) и .
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    KeyboardKey(
                        text = "0",
                        modifier = Modifier
                            .weight(2f)
                            .fillMaxHeight(),
                        onClick = { onKeyClick("0") }
                    )
                    KeyboardKey(
                        text = ".",
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        onClick = { onKeyClick(".") }
                    )
                }
            }

            // Высокая кнопка перехода к следующему полю
            Button(
                onClick = { onKeyClick("→") },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(14.dp),
                contentPadding = PaddingValues(0.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.accent,
                    contentColor = colors.accentContent
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Далее",
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
}

@Composable
private fun KeyboardKey(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val colors = LocalAppColors.current
    val (bgColor, txtColor) = when (text) {
        "⌫" -> colors.backspaceKeyBg to colors.backspaceKeyText
        "C" -> colors.clearKeyBg to colors.clearKeyText
        else -> colors.keyBg to colors.keyText
    }

    Button(
        onClick = onClick,
        modifier = modifier.border(1.dp, colors.keyBorder, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        contentPadding = PaddingValues(0.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = bgColor,
            contentColor = txtColor
        )
    ) {
        if (text == "⌫") {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.Backspace,
                contentDescription = "Стереть символ",
                modifier = Modifier.size(24.dp)
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.headlineSmall,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}