package com.example.pricecomparator

// Точка входа

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.pricecomparator.ui.theme.PriceComparatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PriceComparatorTheme(dynamicColor = false) {
                PriceComparatorScreen()
            }
        }
    }
}