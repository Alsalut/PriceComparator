package com.example.pricecomparator.ui.theme

import androidx.compose.ui.graphics.Color

// ==========================================
// 1. ТЁМНАЯ ТЕМА ("Магазинный контраст")
// Высокая читаемость под лампами и в полумраке
// ==========================================
val DarkBg = Color(0xFF111315)             // Глубокий угольный фон
val DarkCardBg = Color(0xFF1C1F24)         // Карточка (чуть светлее фона для объёма)
val DarkCardBorder = Color(0xFF2E333B)     // Чёткая граница карточки
val DarkInputBg = Color(0xFF141619)        // Утопленное поле ввода
val DarkInputActiveBg = Color(0xFF262118)  // Тёплая подсветка активного поля

val DarkTextPrimary = Color(0xFFF8FAFC)    // Почти белый для максимальной читаемости цифр
val DarkTextSecondary = Color(0xFF94A3B8)  // Спокойный серо-голубой для "за", "руб", №
val DarkAmberAccent = Color(0xFFFBBF24)    // Тёплый янтарь для фокуса и кнопки "Далее"

val DarkKeyBg = Color(0xFF23272F)          // Клавиши цифр
val DarkKeyActionBg = Color(0xFF2D323C)    // Клавиша Backspace
val DarkDangerBg = Color(0xFF351C21)       // Мягкий тёмно-бордовый фон для "C"
val DarkDangerText = Color(0xFFF87171)     // Читаемый кораллово-красный

val DarkWinBg = Color(0xFF132A20)          // Победа: глубокий изумрудный
val DarkWinBorder = Color(0xFF34D399)
val DarkWinText = Color(0xFF6EE7B7)

val DarkTieBg = Color(0xFF162536)          // Ничья: спокойный сапфировый
val DarkTieBorder = Color(0xFF38BDF8)
val DarkTieText = Color(0xFF7DD3FC)

// ==========================================
// 2. СВЕТЛАЯ ТЕМА ("Уютный пастельный")
// Спокойная, мягкая, без кричащих пятен
// ==========================================
val LightBg = Color(0xFFF7F5F2)            // Тёплый молочно-кремовый фон
val LightCardBg = Color(0xFFFFFFFF)        // Чистая белая карточка
val LightCardBorder = Color(0xFFE6E1DA)    // Мягкая песочная обводка
val LightInputBg = Color(0xFFF3F0EC)       // Нежное утопленное поле ввода
val LightInputActiveBg = Color(0xFFEDF7F4) // Мятно-пудровая подсветка активного поля

val LightTextPrimary = Color(0xFF27272A)   // Мягкий графит (приятнее чисто чёрного)
val LightTextSecondary = Color(0xFF78716C) // Тёплый серый для подписей
val LightMintAccent = Color(0xFF2A9D8F)    // Спокойный шалфейно-мятный акцент

val LightKeyBg = Color(0xFFFFFFFF)         // Чистые белые клавиши
val LightKeyActionBg = Color(0xFFECE7E1)   // Тёплый бежево-серый для Backspace
val LightDangerBg = Color(0xFFFDECEC)      // Нежно-розовый для "C"
val LightDangerText = Color(0xFFDC2626)    // Аккуратный красный

val LightWinBg = Color(0xFFE6F6F0)         // Победа: мягкий мятный
val LightWinBorder = Color(0xFF2A9D8F)
val LightWinText = Color(0xFF1E7E72)

val LightTieBg = Color(0xFFEBF4FA)         // Ничья: пудрово-голубой
val LightTieBorder = Color(0xFF60A5FA)
val LightTieText = Color(0xFF2563EB)