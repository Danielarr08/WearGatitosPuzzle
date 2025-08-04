package com.example.weargatitospuzzle.presentation.screens

// Importaciones necesarias para Compose, navegación, colores, padding, etc.
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.wear.compose.material.*
import com.example.weargatitospuzzle.utils.SoundPlayer
import androidx.compose.foundation.layout.padding

@Composable
fun DifficultyScreen(navController: NavController, imageId: Int) {
    // Crea una lista con los niveles de dificultad: 3, 4, 5 y 6
    val difficulties = (3..6).toList() // De 3x3 a 6x6 piezas

    // 📜 Lista vertical adaptada para Wear OS con desplazamiento escalado
    ScalingLazyColumn {

        // Crea una tarjeta por cada nivel de dificultad
        items(difficulties) { level ->

            Card(
                // 👉 Acción al tocar la tarjeta: reproducir sonido y navegar al rompecabezas
                onClick = {
                    SoundPlayer.playClick()
                    navController.navigate("puzzle/$imageId/$level")
                },

                // 🎨 Fondo degradado suave entre dos tonos de verde claro
                backgroundPainter = CardDefaults.cardBackgroundPainter(
                    startBackgroundColor = Color(0xFFE8F5E9), // verde jade muy claro
                    endBackgroundColor = Color(0xFFD0F0D5)    // tono más suave aún
                ),

                // 🎨 Color del texto dentro de la tarjeta: verde más fuerte
                contentColor = Color(0xFF388E3C),

                // 📐 Espaciado alrededor de la tarjeta
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
            ) {
                // 🧩 Texto que indica el tamaño del rompecabezas (ej: 3x3 piezas)
                Text(
                    text = "${level}x$level piezas",  // muestra por ejemplo "4x4 piezas"
                    style = MaterialTheme.typography.title3 // estilo de letra grande
                )
            }
        }
    }
}
