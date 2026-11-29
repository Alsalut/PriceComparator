package com.example.pricecomparator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.pricecomparator.ui.theme.PriceComparatorTheme

// MainActivity — это главный экран-контейнер, с которого Android запускает приложение.
class MainActivity : ComponentActivity() {

    // Метод onCreate вызывается системой один раз при запуске приложения.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent говорит Android: "Рисуй интерфейс с помощью Jetpack Compose"
        setContent {
            // Оборачиваем экран в нашу тему.
            // dynamicColor = false отключает авто-перекраску под обои телефона,
            // чтобы наши пастельные цвета всегда оставались такими, как мы задумали.
            PriceComparatorTheme(dynamicColor = false) {
                // Вызываем наш главный экран приложения
                PriceComparatorScreen()
            }
        }
    }
}