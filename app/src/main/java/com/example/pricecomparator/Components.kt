package com.example.pricecomparator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.rounded.BrightnessMedium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pricecomparator.ui.theme.LocalAppColors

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

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor, shape = RoundedCornerShape(18.dp))
            .border(1.5.dp, borderColor, shape = RoundedCornerShape(18.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Верхняя строка: слева номер, строго по центру вычисленная цена, справа корзина
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(32.dp)
        ) {
            Text(
                text = indexNumber,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colors.secondaryText,
                modifier = Modifier.align(Alignment.CenterStart)
            )

            if (unitPriceText.isNotEmpty()) {
                Text(
                    text = unitPriceText,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.primaryText,
                    maxLines = 1,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onClearCardClick() }
                    .align(Alignment.CenterEnd),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Delete,
                    contentDescription = "Очистить ячейку",
                    tint = colors.deleteIconTint,
                    modifier = Modifier.size(21.dp)
                )
            }
        }

        // Основная область ввода: занимает всю оставшуюся высоту карточки
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LargeInputBox(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                value = quantity,
                isActive = isQtyActive,
                onClick = onQtyClick
            )

            Text(
                text = "за",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = colors.secondaryText
            )

            LargeInputBox(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                value = price,
                isActive = isPriceActive,
                onClick = onPriceClick
            )

            Text(
                text = "руб",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = colors.secondaryText
            )
        }
    }
}

@Composable
fun LargeInputBox(
    modifier: Modifier = Modifier,
    value: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val colors = LocalAppColors.current
    val borderColor = if (isActive) colors.inputActiveBorder else colors.cardBorder
    val borderWidth = if (isActive) 2.5.dp else 1.dp
    val boxBackground = if (isActive) colors.inputActiveBg else colors.inputBg

    BoxWithConstraints(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(boxBackground)
            .border(borderWidth, borderColor, RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(horizontal = 10.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        // Рассчитываем максимально крупный шрифт так, чтобы 5 символов всегда помещались по ширине и высоте
        val density = LocalDensity.current
        val maxFontByWidth = (maxWidth.value / 3.3f).coerceIn(22f, 40f)
        val maxFontByHeight = (maxHeight.value * 0.62f).coerceIn(22f, 40f)
        val adaptiveFontSize = minOf(maxFontByWidth, maxFontByHeight) / density.fontScale

        Text(
            text = value,
            fontSize = adaptiveFontSize.sp,
            fontWeight = FontWeight.Bold,
            color = colors.primaryText,
            maxLines = 1,
            softWrap = false,
            textAlign = TextAlign.End
        )
    }
}

@Composable
fun CustomKeyboard(
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onKeyClick: (String) -> Unit
) {
    val colors = LocalAppColors.current
    val buttons = listOf(
        listOf("7", "8", "9", "⌫"),
        listOf("4", "5", "6", "C"),
        listOf("1", "2", "3", "THEME"),
        listOf("0", ".", "→")
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        for (row in buttons) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (btnText in row) {
                    val isNextButton = (btnText == "→")
                    val isThemeButton = (btnText == "THEME")
                    val btnWeight = if (isNextButton) 2f else 1f

                    val (bgColor, txtColor) = when (btnText) {
                        "⌫" -> colors.backspaceKeyBg to colors.backspaceKeyText
                        "C" -> colors.clearKeyBg to colors.clearKeyText
                        "→" -> colors.nextKeyBg to colors.nextKeyText
                        "THEME" -> colors.cardBg to colors.accentText
                        else -> colors.keyBg to colors.keyText
                    }

                    Button(
                        onClick = {
                            if (isThemeButton) onToggleTheme() else onKeyClick(btnText)
                        },
                        modifier = Modifier
                            .weight(btnWeight)
                            .fillMaxHeight(),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(0.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = bgColor,
                            contentColor = txtColor
                        )
                    ) {
                        when {
                            isNextButton -> {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Далее",
                                    modifier = Modifier.size(32.dp)
                                )
                            }

                            isThemeButton -> {
                                Icon(
                                    imageVector = Icons.Rounded.BrightnessMedium,
                                    contentDescription = if (isDarkTheme) "Светлая тема" else "Тёмная тема",
                                    modifier = Modifier.size(26.dp)
                                )
                            }

                            else -> {
                                Text(
                                    text = btnText,
                                    fontSize = 25.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}