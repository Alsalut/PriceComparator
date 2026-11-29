package com.example.pricecomparator // <-- ОСТАВЬ СВОЮ ПЕРВУЮ СТРОЧКУ!

import android.os.Bundle
import android.view.HapticFeedbackConstants
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PriceComparatorScreen()
        }
    }
}

@Composable
fun PriceComparatorScreen() {
    var qty1 by remember { mutableStateOf("") }
    var price1 by remember { mutableStateOf("") }
    var qty2 by remember { mutableStateOf("") }
    var price2 by remember { mutableStateOf("") }

    var activeField by remember { mutableIntStateOf(1) }
    val view = LocalView.current

    // --- БЛОК МАТЕМАТИКИ ---
    val q1 = qty1.toDoubleOrNull()
    val p1 = price1.toDoubleOrNull()
    val q2 = qty2.toDoubleOrNull()
    val p2 = price2.toDoubleOrNull()

    val unitPrice1: Double? = if (q1 != null && p1 != null && q1 > 0.0 && p1 > 0.0) {
        p1 / q1
    } else null

    val unitPrice2: Double? = if (q2 != null && p2 != null && q2 > 0.0 && p2 > 0.0) {
        p2 / q2
    } else null

    val unitText1 = if (unitPrice1 != null) {
        String.format(Locale.US, "%.2f ₽ / ед.", unitPrice1)
    } else ""

    val unitText2 = if (unitPrice2 != null) {
        String.format(Locale.US, "%.2f ₽ / ед.", unitPrice2)
    } else ""

    val greenBg = Color(0xFFD7F5DC)   // Нежно-зелёный для победителя
    val blueBg = Color(0xFFD6EEFF)    // Нежно-голубой для ничьей
    val defaultBg = Color.White       // Обычный белый фон

    var card1TargetColor = defaultBg
    var card2TargetColor = defaultBg
    var resultBannerText = ""
    var resultBannerColor = Color(0xFF2E7D32)

    if (unitPrice1 != null && unitPrice2 != null) {
        if (abs(unitPrice1 - unitPrice2) < 0.0001) {
            card1TargetColor = blueBg
            card2TargetColor = blueBg
            resultBannerText = "Цена одинаковая"
            resultBannerColor = Color(0xFF0277BD)
        } else if (unitPrice1 < unitPrice2) {
            card1TargetColor = greenBg
            val diffPercent = ((unitPrice2 - unitPrice1) / unitPrice2 * 100).roundToInt()
            resultBannerText = if (diffPercent > 0) "Выгода $diffPercent%" else "Выгода <1%"
            resultBannerColor = Color(0xFF2E7D32)
        } else {
            card2TargetColor = greenBg
            val diffPercent = ((unitPrice1 - unitPrice2) / unitPrice1 * 100).roundToInt()
            resultBannerText = if (diffPercent > 0) "Выгода $diffPercent%" else "Выгода <1%"
            resultBannerColor = Color(0xFF2E7D32)
        }
    }

    val card1Color by animateColorAsState(targetValue = card1TargetColor, label = "card1Color")
    val card2Color by animateColorAsState(targetValue = card2TargetColor, label = "card2Color")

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
            .systemBarsPadding() // Защита от наезда на верхнюю и нижнюю системные панели
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // ВЕРХНЯЯ КАРТОЧКА
        ProductCard(
            modifier = Modifier.weight(1f),
            title = "Товар 1",
            backgroundColor = card1Color,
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
            unitPriceText = unitText1
        )

        // РАЗДЕЛИТЕЛЬ С РЕЗУЛЬТАТОМ ВЫГОДЫ
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(32.dp),
            contentAlignment = Alignment.Center
        ) {
            if (resultBannerText.isNotEmpty()) {
                Text(
                    text = resultBannerText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = resultBannerColor
                )
            }
        }

        // НИЖНЯЯ КАРТОЧКА
        ProductCard(
            modifier = Modifier.weight(1f),
            title = "Товар 2",
            backgroundColor = card2Color,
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
            unitPriceText = unitText2
        )

        // КОНТРАСТНАЯ КЛАВИАТУРА
        CustomKeyboard(
            modifier = Modifier.weight(1.25f),
            onKeyClick = { key -> onKeyPress(key) }
        )
    }
}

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
        // Заголовок карточки ("Товар 1" / "Товар 2")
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
        Text(text = label, fontSize = 19.sp, fontWeight = FontWeight.Medium, color = Color(0xFF212121))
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
// Твои контрастные цвета для плохого освещения в магазине
    val digitBgColor = Color(0xFF121212)
    val actionBgColor = Color(0xFF262626) // Чуть светлее для управляющих клавиш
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