package com.example.pricecomparator

import android.content.res.Configuration
import android.view.HapticFeedbackConstants
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BrightnessMedium
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pricecomparator.ui.theme.LocalAppColors
import com.example.pricecomparator.ui.theme.PriceComparatorTheme

@Composable
fun PriceComparatorScreen(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val colors = LocalAppColors.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    // rememberSaveable сохраняет введённые числа при повороте экрана
    var qty1 by rememberSaveable { mutableStateOf("") }
    var price1 by rememberSaveable { mutableStateOf("") }
    var qty2 by rememberSaveable { mutableStateOf("") }
    var price2 by rememberSaveable { mutableStateOf("") }
    var activeField by rememberSaveable { mutableIntStateOf(1) }

    val view = LocalView.current

    val result = calculateComparison(qty1, price1, qty2, price2, colors)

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
            .background(colors.background)
            .systemBarsPadding()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // Шапка: "Сравни" слева, переключатель темы справа
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(if (isLandscape) 34.dp else 40.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Сравни",
                fontSize = if (isLandscape) 19.sp else 22.sp,
                fontWeight = FontWeight.Bold,
                color = colors.primaryText
            )

            IconButton(
                onClick = {
                    view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                    onToggleTheme()
                }
            ) {
                Icon(
                    imageVector = Icons.Rounded.BrightnessMedium,
                    contentDescription = if (isDarkTheme) "Включить светлую тему" else "Включить тёмную тему",
                    tint = colors.accentText
                )
            }
        }

        if (isLandscape) {
            // АЛЬБОМНАЯ ОРИЕНТАЦИЯ: слева ячейки, справа клавиатура
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1.1f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ProductCard(
                        modifier = Modifier.weight(1f),
                        indexNumber = "1",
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
                            .height(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (result.bannerText.isNotEmpty()) {
                            Text(
                                text = result.bannerText,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = result.bannerColor
                            )
                        }
                    }

                    ProductCard(
                        modifier = Modifier.weight(1f),
                        indexNumber = "2",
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
                }

                CustomKeyboard(
                    modifier = Modifier
                        .weight(0.9f)
                        .fillMaxHeight(),
                    onKeyClick = { key -> onKeyPress(key) }
                )
            }
        } else {
            // ПОРТРЕТНАЯ ОРИЕНТАЦИЯ: всё друг под другом
            ProductCard(
                modifier = Modifier.weight(1f),
                indexNumber = "1",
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
                    .height(30.dp),
                contentAlignment = Alignment.Center
            ) {
                if (result.bannerText.isNotEmpty()) {
                    Text(
                        text = result.bannerText,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = result.bannerColor
                    )
                }
            }
            ProductCard(
                modifier = Modifier.weight(1f),
                indexNumber = "2",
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
                modifier = Modifier.weight(1.35f),
                onKeyClick = { key -> onKeyPress(key) }
            )
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun PriceComparatorPreview() {
    PriceComparatorTheme(darkTheme = true) {
        PriceComparatorScreen(isDarkTheme = true, onToggleTheme = {})
    }
}