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
import androidx.compose.material3.MaterialTheme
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

@Composable
fun PriceComparatorScreen(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val colors = LocalAppColors.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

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

    fun handleToggleTheme() {
        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
        onToggleTheme()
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
                if (!current.contains(".") && current.length < 6) {
                    val updated = if (current.isEmpty()) "0." else "$current."
                    setCurrentValue(updated)
                }
            }

            else -> {
                if (current.length < 7) {
                    val updated = if (current == "0") key else current + key
                    setCurrentValue(updated)
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .systemBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        if (isLandscape) {
            // АЛЬБОМНАЯ ОРИЕНТАЦИЯ
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1.1f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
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
                        isWinningDisplay = result.isCard1DisplayGreen,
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
                            .height(26.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = result.bannerText,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = result.bannerColor
                        )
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
                        isWinningDisplay = result.isCard2DisplayGreen,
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

                Column(
                    modifier = Modifier
                        .weight(0.9f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        ThemeToggleButton(
                            isDarkTheme = isDarkTheme,
                            onToggleTheme = ::handleToggleTheme
                        )
                    }

                    CustomKeyboard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        onKeyClick = ::onKeyPress
                    )
                }
            }
        } else {
            // ПОРТРЕТНАЯ ОРИЕНТАЦИЯ
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Верхняя панель: заголовок + переключатель темы
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Сравнение цен",
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp),
                        color = colors.headerText,
                        modifier = Modifier.weight(1f)
                    )

                    ThemeToggleButton(
                        isDarkTheme = isDarkTheme,
                        onToggleTheme = ::handleToggleTheme
                    )
                }

                ProductCard(
                    modifier = Modifier.weight(1f),
                    indexNumber = "1",
                    backgroundColor = card1Color,
                    borderColor = result.card1Border,
                    quantity = qty1,
                    price = price1,
                    isQtyActive = (activeField == 1),
                    isPriceActive = (activeField == 2),
                    isWinningDisplay = result.isCard1DisplayGreen,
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
                    Text(
                        text = result.bannerText,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = result.bannerColor
                    )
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
                    isWinningDisplay = result.isCard2DisplayGreen,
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
                    modifier = Modifier.weight(1.32f),
                    onKeyClick = ::onKeyPress
                )
            }
        }
    }
}