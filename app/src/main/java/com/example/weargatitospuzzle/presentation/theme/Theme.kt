package com.example.weargatitospuzzle.presentation.theme

// 📦 Importaciones necesarias para temas en Compose y Wear OS
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Typography

// 🎨 Paleta de colores personalizada: verde y blanco
// Esta paleta se aplica globalmente en toda la interfaz

private val WearGreenWhiteColorPalette = Colors(
    primary = Color(0xFF4CAF50),        // ✅ Color principal (verde jade), usado en botones, íconos, etc.
    onPrimary = Color.White,            // ✅ Texto o íconos sobre fondo "primary"
    background = Color.White,           // ✅ Color de fondo general (pantallas, columnas)
    onBackground = Color(0xFF4CAF50),   // ✅ Texto sobre el fondo (verde para contraste)
    surface = Color(0xFFE8F5E9),        // ✅ Color para tarjetas, botones o áreas elevadas
    onSurface = Color.Black             // ✅ Texto sobre superficie clara
)

// 🌈 Tema general de la app con tipografía y colores definidos
@Composable
fun WearGatitosPuzzleTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = WearGreenWhiteColorPalette, // Aplica la paleta anterior
        typography = Typography(),           // Tipografía por defecto (puedes personalizarla)
        content = content                    // Contenido visual al que se aplicará el tema
    )
}
