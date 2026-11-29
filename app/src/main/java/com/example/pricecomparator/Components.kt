package com.example.pricecomparator

// Строительные кубики интерфейса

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pricecomparator.ui.theme.BlueBackground
import com.example.pricecomparator.ui.theme.BlueText
import com.example.pricecomparator.ui.theme.GreenBackground
import com.example.pricecomparator.ui.theme.GreenText
import com.example.pricecomparator.ui.theme.OrangeBackground
import com.example.pricecomparator.ui.theme.PinkBackground
import com.example.pricecomparator.ui.theme.RedText
import com.example.pricecomparator.ui.theme.YellowText

@Composable
fun ProductCard(
    modifier: Modifier = Modifier,
    title: String,
    backgroundColor: Color,
    borderColor: Color = Color(0xFFE5E7EB),
    quantity: String,
    price: String,
    isQtyActive: Boolean,
    isPriceActive: Boolean,
    onQtyClick: () -> Unit,
    onPriceClick: () -> Unit,
    onClearCardClick: () -> Unit,
    unitPriceText: String
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor, shape = RoundedCornerShape(18.dp))
            .border(1.5.dp, borderColor, shape = RoundedCornerShape(18.dp))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B7280)
        )

        InputRow(
            label = "Количество",
            value = quantity,
            isActive = isQtyActive,
            onClick = onQtyClick
        )

        InputRow(
            label = "Стоимость",
            value = price,
            isActive = isPriceActive,
            onClick = onPriceClick
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = unitPriceText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937)
            )
            Button(
                onClick = onClearCardClick,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PinkBackground, // Нежно-розовый фон, как у C
                    contentColor = RedText    // Красная иконка, как у C
                )
            ) {
                Icon(
                    imageVector = Icons.Outlined.Delete,
                    contentDescription = "Очистить товар",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
fun InputRow(
    label: String,
    value: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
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
        Box(
            modifier = Modifier
                .width(160.dp)
                .height(44.dp)
                .background(boxBackground, RoundedCornerShape(10.dp))
                .border(borderWidth, borderColor, RoundedCornerShape(10.dp))
                .clickable { onClick() }
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.CenterEnd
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

@Composable
fun CustomKeyboard(
    modifier: Modifier = Modifier,
    onKeyClick: (String) -> Unit
) {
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

                        // Вся клавиатура в единой нежной пастельной гамме!
                        val (bgColor, txtColor) = when (btnText) {
                            "⌫" -> OrangeBackground to YellowText // Нежно-песочный + янтарный
                            "C" -> PinkBackground to RedText // Нежно-розовый + красный
                            "→" -> GreenBackground to GreenText // Нежно-зелёный + изумрудный
                            else -> BlueBackground to BlueText // нежно-голубой + голубой
                        }

                        // Удали строку val textSize = ..., она больше не нужна

                        Button(
                            onClick = { onKeyClick(btnText) },
                            modifier = Modifier
                                .weight(btnWeight)
                                .fillMaxHeight(),
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(0.dp),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = bgColor,
                                contentColor = txtColor
                            )
                        ) {
                            if (isNextButton) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Далее",
                                    modifier = Modifier.size(36.dp)
                                )
                            } else {
                                Text(
                                    text = btnText,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    } else {
                        // ВОТ ЭТА РАСПОРКА ДЕРЖИТ РЯД "1 2 3" В РОВНОЙ СЕТКЕ:
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}