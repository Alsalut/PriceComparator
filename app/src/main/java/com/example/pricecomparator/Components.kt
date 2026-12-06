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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pricecomparator.ui.theme.LocalAppColors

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
            contentDescription = if (isDarkTheme) "Светлая тема" else "Розовая тема",
            tint = if (colors.isMonoPink) Color.White else colors.accent,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = if (isDarkTheme) "Светлая" else "Розовая",
            style = MaterialTheme.typography.labelMedium,
            color = colors.headerText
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
    isWinningDisplay: Boolean = false,
    onQtyClick: () -> Unit,
    onPriceClick: () -> Unit,
    onClearCardClick: () -> Unit,
    unitPriceText: String
) {
    val colors = LocalAppColors.current
    val animatedBg by animateColorAsState(targetValue = backgroundColor, label = "cardBg")
    val animatedBorder by animateColorAsState(targetValue = borderColor, label = "cardBorder")

    val cardTextColor = if (!colors.isMonoPink) {
        when (backgroundColor) {
            colors.winBg -> colors.winText
            colors.tieBg -> colors.tieText
            else -> colors.secondaryText
        }
    } else {
        colors.secondaryText
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(animatedBg)
            .border(1.5.dp, animatedBorder, RoundedCornerShape(20.dp))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Верхняя строка: номер слева и корзина справа
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Вариант $indexNumber",
                style = MaterialTheme.typography.labelMedium,
                color = cardTextColor
            )

            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .size(28.dp)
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

        // Основная область ввода: компактная высота 48.dp (чуть выше цифр) для всех тем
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
                        .height(48.dp),
                    value = quantity,
                    placeholder = "Вес / шт",
                    isActive = isQtyActive,
                    isWinning = isWinningDisplay,
                    onClick = onQtyClick
                )

                Text(
                    text = "за",
                    style = MaterialTheme.typography.bodyLarge,
                    color = cardTextColor
                )

                LargeInputBox(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    value = price,
                    placeholder = "Цена",
                    isActive = isPriceActive,
                    isWinning = isWinningDisplay,
                    onClick = onPriceClick
                )

                Text(
                    text = "₽",
                    style = MaterialTheme.typography.bodyLarge,
                    color = cardTextColor
                )
            }
        }

        // Нижняя строка: "Х ₽ / за ед." по центру
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(20.dp),
            contentAlignment = Alignment.Center
        ) {
            if (unitPriceText.isNotEmpty()) {
                Text(
                    text = unitPriceText,
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 14.sp),
                    color = cardTextColor,
                    maxLines = 1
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
    isWinning: Boolean = false,
    onClick: () -> Unit
) {
    val colors = LocalAppColors.current

    // Если поле активно, оно темнее неактивного; если неактивно и карточка победила — зелёное
    val targetBg = when {
        isActive && isWinning -> colors.inputWinBg.copy(
            red = colors.inputWinBg.red * 0.90f,
            green = colors.inputWinBg.green * 0.90f,
            blue = colors.inputWinBg.blue * 0.90f
        )

        isActive -> colors.inputActiveBg
        isWinning -> colors.inputWinBg
        else -> colors.inputBg
    }

    val targetBorder = when {
        isActive -> colors.inputActiveBorder
        colors.isMonoPink -> Color(0xFF962854)
        else -> colors.cardBorder
    }

    val borderColor by animateColorAsState(targetValue = targetBorder, label = "inputBorder")
    val boxBackground by animateColorAsState(targetValue = targetBg, label = "inputBg")
    val borderWidth = if (isActive) 2.dp else 1.dp

    // Изящно-тонкий стиль цифр (как на 2-м фото)
    var fontSizeSp by remember(value) { mutableFloatStateOf(32f) }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(11.dp))
            .background(boxBackground)
            .border(borderWidth, borderColor, RoundedCornerShape(11.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        if (value.isEmpty()) {
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Light
                ),
                color = if (colors.isMonoPink) Color(0xFF707874) else colors.secondaryText.copy(
                    alpha = 0.55f
                ),
                maxLines = 1,
                softWrap = false,
                textAlign = TextAlign.End
            )
        } else {
            Text(
                text = value,
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = fontSizeSp.sp,
                    lineHeight = (fontSizeSp + 2f).sp,
                    fontWeight = FontWeight.ExtraLight,
                    letterSpacing = 0.6.sp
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
// Визуально приподнятый, выпуклый цифровой блок (как панель кнопок на 1-м фото)
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = colors.keypadBlockBg,
        shadowElevation = if (colors.isMonoPink) 8.dp else 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = if (colors.isMonoPink) {
                        Brush.verticalGradient(
                            colors = listOf(
                                colors.keypadHighlight.copy(alpha = 0.32f),
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.14f)
                            )
                        )
                    } else {
                        Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                    }
                )
                .border(
                    width = 1.5.dp,
                    brush = if (colors.isMonoPink) {
                        Brush.verticalGradient(
                            colors = listOf(
                                colors.keypadHighlight.copy(alpha = 0.85f),
                                colors.cardBorder
                            )
                        )
                    } else {
                        Brush.verticalGradient(listOf(colors.cardBorder, colors.cardBorder))
                    },
                    shape = RoundedCornerShape(22.dp)
                )
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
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
                val shape =
                    if (colors.isMonoPink) RoundedCornerShape(15.dp) else RoundedCornerShape(14.dp)
                Button(
                    onClick = { onKeyClick("→") },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .border(
                            width = if (colors.isMonoPink) 1.5.dp else 0.dp,
                            color = if (colors.isMonoPink) Color(0xFF781E42) else Color.Transparent,
                            shape = shape
                        ),
                    shape = shape,
                    contentPadding = PaddingValues(0.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = if (colors.isMonoPink) 3.dp else 0.dp,
                        pressedElevation = 0.dp
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (colors.isMonoPink) colors.accent else colors.winBg,
                        contentColor = if (colors.isMonoPink) colors.accentContent else colors.winText
                    )
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "Далее",
                        modifier = Modifier.size(28.dp)
                    )
                }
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
    val shape = if (colors.isMonoPink) RoundedCornerShape(15.dp) else RoundedCornerShape(14.dp)
    Button(
        onClick = onClick,
        modifier = modifier
            .border(
                width = if (colors.isMonoPink) 1.5.dp else 1.dp,
                color = colors.keyBorder,
                shape = shape
            )
            .drawWithContent {
                drawContent()
                if (colors.isMonoPink) {
// Лёгкий верхний блик на каждой клавише для рельефности
                    drawLine(
                        color = Color.White.copy(alpha = 0.22f),
                        start = Offset(16f, 2f),
                        end = Offset(size.width - 16f, 2f),
                        strokeWidth = 2f
                    )
                }
            },
        shape = shape,
        contentPadding = PaddingValues(0.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = if (colors.isMonoPink) 3.dp else 0.dp,
            pressedElevation = 0.dp
        ),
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
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraLight
                ),
                maxLines = 1,
                softWrap = false
            )
        }
    }
}