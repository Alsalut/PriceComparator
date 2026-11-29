package com.example.pricecomparator

// Строительные кубики интерфейса

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProductCard(
    modifier: Modifier = Modifier,
    title: String,
    backgroundColor: Color,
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
            .background(backgroundColor, shape = RoundedCornerShape(16.dp))
            .border(1.dp, Color.LightGray, shape = RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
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
                color = Color(0xFF212121)
            )
            OutlinedButton(
                onClick = onClearCardClick,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                modifier = Modifier.height(36.dp)
            ) {
                Text("🗑", fontSize = 16.sp)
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
    val borderColor = if (isActive) Color(0xFF1976D2) else Color.Gray
    val borderWidth = if (isActive) 3.dp else 1.5.dp
    val boxBackground = if (isActive) Color(0xFFE3F2FD) else Color.White

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 19.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF212121)
        )
        Box(
            modifier = Modifier
                .width(160.dp)
                .height(44.dp)
                .background(boxBackground, RoundedCornerShape(8.dp))
                .border(borderWidth, borderColor, RoundedCornerShape(8.dp))
                .clickable { onClick() }
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = value,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF121212)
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

    val digitBgColor = Color(0xFF121212)
    val actionBgColor = Color(0xFF262626)
    val amberTextColor = Color(0xFFFFB74D)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        for (row in buttons) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                for (btnText in row) {
                    if (btnText.isNotEmpty()) {
                        val btnWeight = if (btnText == "→") 2f else 1f
                        val isAction = btnText in listOf("⌫", "C", "→")

                        Button(
                            onClick = { onKeyClick(btnText) },
                            modifier = Modifier
                                .weight(btnWeight)
                                .fillMaxHeight(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isAction) actionBgColor else digitBgColor,
                                contentColor = amberTextColor
                            )
                        ) {
                            Text(
                                text = btnText,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}