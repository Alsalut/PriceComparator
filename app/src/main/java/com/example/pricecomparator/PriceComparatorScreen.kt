package com.example.pricecomparator

// Главный экран и управление вводом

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
    var qty1 by remember { mutableStateOf("") }
    var price1 by remember { mutableStateOf("") }
    var qty2 by remember { mutableStateOf("") }
    var price2 by remember { mutableStateOf("") }

    var activeField by remember { mutableIntStateOf(1) }
    val view = LocalView.current

    // Вызываем наш отдельный калькулятор из файла PriceCalculator.kt
    val result = calculateComparison(qty1, price1, qty2, price2)

    val card1Color by animateColorAsState(targetValue = result.card1Color, label = "card1Color")
    val card2Color by animateColorAsState(targetValue = result.card2Color, label = "card2Color")

    fun getValueByIndex(index: Int): String = when (index) {
        1 -> qty1
        2 -> price1
        3 -> qty2
        else -> price2
    }

    fun setCurrentValue(newValue: String) {
        when (activeField) {
            1 -> qty1 = newValue
            2 -> price1 = newValue
            3 -> qty2 = newValue
            4 -> price2 = newValue
        }
    }

    fun moveFocusToNextEmpty() {
        val order = when (activeField) {
            1 -> listOf(2, 3, 4)
            2 -> listOf(3, 4, 1)
            3 -> listOf(4, 1, 2)
            else -> listOf(1, 2, 3)
        }
        val nextEmpty = order.firstOrNull { index -> getValueByIndex(index).isEmpty() }
        if (nextEmpty != null) {
            activeField = nextEmpty
        }
    }

    fun onKeyPress(key: String) {
        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
        val current = getValueByIndex(activeField)

        when (key) {
            "C" -> {
                qty1 = ""
                price1 = ""
                qty2 = ""
                price2 = ""
                activeField = 1
            }
            "⌫" -> {
                if (current.isNotEmpty()) {
                    setCurrentValue(current.dropLast(1))
                }
            }
            "→" -> {
                activeField = if (activeField < 4) activeField + 1 else 1
            }
            "." -> {
                if (!current.contains(".")) {
                    val updated = if (current.isEmpty()) "0." else "$current."
                    setCurrentValue(updated)
                }
            }
            else -> {
                if (current.length < 8) {
                    val updated = if (current == "0") key else current + key
                    setCurrentValue(updated)

                    if (updated.contains(".")) {
                        val parts = updated.split(".")
                        if (parts.size == 2 && parts[1].length == 2) {
                            moveFocusToNextEmpty()
                        }
                    }
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .systemBarsPadding()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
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

        CustomKeyboard(
            modifier = Modifier.weight(1.25f),
            onKeyClick = { key -> onKeyPress(key) }
        )
    }
}