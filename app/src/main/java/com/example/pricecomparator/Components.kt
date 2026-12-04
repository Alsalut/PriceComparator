package com.example.pricecomparator

// @Composable означает, что эта функция рисует элемент интерфейса.
// ProductCard — это карточка одного товара ("Товар 1" или "Товар 2").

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
            .background(backgroundColor, shape = RoundedCornerShape(16.dp))
            .border(1.5.dp, borderColor, shape = RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Верхняя строка: номер ячейки слева, корзина справа
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = indexNumber,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = colors.secondaryText
            )

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onClearCardClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Delete,
                    contentDescription = "Очистить ячейку",
                    tint = colors.deleteIconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Средняя строка: [Поле количества] "за" [Поле цены] "руб"
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CompactInputBox(
                modifier = Modifier.weight(1f),
                value = quantity,
                isActive = isQtyActive,
                onClick = onQtyClick
            )

            Text(
                text = "за",
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                color = colors.secondaryText
            )

            CompactInputBox(
                modifier = Modifier.weight(1f),
                value = price,
                isActive = isPriceActive,
                onClick = onPriceClick
            )

            Text(
                text = "руб",
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                color = colors.secondaryText
            )
        }

        // Нижняя строка: цена за единицу (резервируем высоту, чтобы карточка не прыгала)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(22.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            if (unitPriceText.isNotEmpty()) {
                Text(
                    text = unitPriceText,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.primaryText
                )
            }
        }
    }
}

@Composable
fun CompactInputBox(
    modifier: Modifier = Modifier,
    value: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val colors = LocalAppColors.current
    val borderColor = if (isActive) colors.inputActiveBorder else colors.cardBorder
    val borderWidth = if (isActive) 2.dp else 1.dp
    val boxBackground = if (isActive) colors.inputActiveBg else colors.inputBg

    Box(
        modifier = modifier
            .height(46.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(boxBackground)
            .border(borderWidth, borderColor, RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .padding(horizontal = 10.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Text(
            text = value,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = colors.primaryText,
            maxLines = 1,
            textAlign = TextAlign.End
        )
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
        listOf("1", "2", "3", ""),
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
                    if (btnText.isNotEmpty()) {
                        val isNextButton = (btnText == "→")
                        val btnWeight = if (isNextButton) 2f else 1f

                        val (bgColor, txtColor) = when (btnText) {
                            "⌫" -> colors.backspaceKeyBg to colors.backspaceKeyText
                            "C" -> colors.clearKeyBg to colors.clearKeyText
                            "→" -> colors.nextKeyBg to colors.nextKeyText
                            else -> colors.keyBg to colors.keyText
                        }

                        Button(
                            onClick = { onKeyClick(btnText) },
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
                            if (isNextButton) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Далее",
                                    modifier = Modifier.size(32.dp)
                                )
                            } else {
                                Text(
                                    text = btnText,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}