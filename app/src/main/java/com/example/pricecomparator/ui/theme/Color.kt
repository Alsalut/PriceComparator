package com.example.pricecomparator.ui.theme

import androidx.compose.ui.graphics.Color

// ==========================================
// 1. ТЁМНАЯ ТЕМА (цвета как на 1-м скриншоте)
// ==========================================
val DarkBg = Color(0xFF121212)             // Основной фон
val DarkCardBg = Color(0xFF1E1E1E)         // Карточка
val DarkCardBorder = Color(0xFF2E2E2E)     // Граница карточки
val DarkInputBg = Color(0xFF161616)        // Неактивное поле ввода
val DarkInputActiveBg = Color(0xFF2B2216)  // Активное поле с тёплым оттенком

val DarkTextPrimary = Color(0xFFFFB74D)    // Янтарные цифры
val DarkTextSecondary = Color(0xFF9E9E9E)  // Серый текст ("Вариант 1", "за", "₽", "Или")
val DarkAmberAccent = Color(0xFFFFB74D)    // Рамка активного поля, иконка темы и кнопка "→"

val DarkKeyBg = Color(0xFF242424)          // Клавиши цифр
val DarkKeyActionBg = Color(0xFF242424)    // Клавиша Backspace
val DarkDangerBg = Color(0xFF242424)       // Фон кнопки "C"
val DarkDangerText = Color(0xFFE57373)     // Красная буква "C" и иконка корзины

// ==========================================
// 2. СВЕТЛАЯ ТЕМА (цвета как на 2-м скриншоте)
// ==========================================
val LightBg = Color(0xFFF3F4F6)            // Светло-серый фон
val LightCardBg = Color(0xFFFFFFFF)        // Белая карточка
val LightCardBorder = Color(0xFFE2E4E8)    // Граница карточки
val LightInputBg = Color(0xFFF1F2F4)       // Неактивное поле ввода
val LightInputActiveBg = Color(0xFFE3F2FD) // Нежно-голубое активное поле
val LightInputActiveBorder = Color(0xFF0277BD) // Синяя рамка активного поля

val LightTextPrimary = Color(0xFF1C2430)   // Тёмные цифры в поле ввода
val LightTextSecondary = Color(0xFF6B7280) // Серый текст подписей
val LightMintAccent = Color(0xFF0277BD)    // Синий акцент для цифр и иконки темы

val LightKeyBg = Color(0xFFE3F2FD)         // Голубые клавиши цифр
val LightKeyActionBg = Color(0xFFFEF0C7)   // Кремово-жёлтая клавиша Backspace
val LightKeyActionText = Color(0xFFD97706) // Янтарный значок Backspace
val LightDangerBg = Color(0xFFFCE4E4)      // Нежно-розовая кнопка "C"
val LightDangerText = Color(0xFFD32F2F)    // Красная буква "C" и корзина

// ==========================================
// 3. ЕДИНЫЕ ЦВЕТА ПОБЕДЫ И НИЧЬЕЙ (для обеих тем)
// ==========================================
// Зелёный — как клавиша "Стрелка" на светлом скриншоте
val SharedWinBg = Color(0xFFD4EDDA)
val SharedWinBorder = Color(0xFF28A745)
val SharedWinText = Color(0xFF1B7E32)

// Голубой — как цифровые клавиши на светлом скриншоте
val SharedTieBg = Color(0xFFE3F2FD)
val SharedTieBorder = Color(0xFF0288D1)
val SharedTieText = Color(0xFF0277BD)