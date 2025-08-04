package com.example.weargatitospuzzle.presentation.screens

// 📦 Importaciones necesarias para Composables, navegación, diseño, animación, etc.
import androidx.compose.runtime.*
import androidx.navigation.NavController
import androidx.wear.compose.material.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.animation.core.*
import com.example.weargatitospuzzle.R
import com.example.weargatitospuzzle.utils.SoundPlayer // 👈 Asegúrate de importar esto

@Composable
fun MainScreen(navController: NavController) {

    // 🔄 Estado para saber si el botón ha sido presionado (usado para animación)
    var isPressed by remember { mutableStateOf(false) }

    // 🎯 Animación de rebote cuando se presiona el botón
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.9f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "scale_animation"
    )

    // 📱 Contenedor general de la pantalla
    Scaffold {
        Box(modifier = Modifier.fillMaxSize()) {

            // 🐱 Imagen de fondo del gatito (cat_start.png)
            Image(
                painter = painterResource(id = R.drawable.cat_start),
                contentDescription = "Gatito aplaudiendo",
                modifier = Modifier.fillMaxSize()
            )

            // 🔘 Botón centrado en la parte baja
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 41.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Button(
                    onClick = {
                        isPressed = true // Activa la animación
                        SoundPlayer.playPop() // 🔊 Reproduce sonido "pop"
                        navController.navigate("image_selection") // Cambia de pantalla
                    },
                    modifier = Modifier
                        .scale(scale)
                        .size(56.dp)
                        .clip(CircleShape),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF4CAF50),
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_play_arrow),
                        contentDescription = "Play"
                    )
                }
            }
        }
    }

    // 🔄 Restablece el estado del botón 150ms después del toque
    LaunchedEffect(isPressed) {
        if (isPressed) {
            kotlinx.coroutines.delay(150)
            isPressed = false
        }
    }
}
