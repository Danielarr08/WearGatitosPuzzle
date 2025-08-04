package com.example.weargatitospuzzle.presentation.screens

// 📦 Importaciones necesarias para usar imágenes, layout y navegación
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.google.accompanist.pager.* // Librería para carruseles (paginación)
import androidx.wear.compose.material.*
import com.example.weargatitospuzzle.R
import com.example.weargatitospuzzle.utils.SoundPlayer

// 🧪 Activamos el uso experimental del carrusel (pager)
@OptIn(ExperimentalPagerApi::class)
@Composable
fun ImageCarouselScreen(navController: NavController) {

    // 🖼️ Lista con los IDs de las imágenes de los gatitos
    val images = listOf(
        R.drawable.cat1,
        R.drawable.cat2,
        R.drawable.cat3,
        R.drawable.cat4,
        R.drawable.cat5,
        R.drawable.cat6,
        R.drawable.cat7,
        R.drawable.cat8,
        R.drawable.cat9,
        R.drawable.cat10
    )

    // 🌀 Estado del carrusel (en qué imagen está el usuario)
    val pagerState = rememberPagerState()

    // 📦 Contenedor principal de toda la pantalla
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        // 🔄 Carrusel de imágenes con paginación horizontal
        HorizontalPager(count = images.size, state = pagerState) { page ->

            // 🃏 Cada imagen está dentro de una tarjeta
            Card(
                modifier = Modifier
                    .padding(10.dp)     // Espaciado externo
                    .size(140.dp),      // Tamaño del recuadro
                onClick = {
                    // 🔊 Reproduce sonido y navega a selección de dificultad
                    SoundPlayer.playClick()
                    navController.navigate("difficulty_selection/${images[page]}")
                }
            ) {
                // 🖼️ Muestra la imagen del gatito
                Image(
                    painter = painterResource(images[page]),
                    contentDescription = "Gatito ${page + 1}",
                    contentScale = ContentScale.Crop, // Recorta para llenar el recuadro
                    modifier = Modifier.fillMaxSize()  // Ocupa todo el tamaño del Card
                )
            }
        }

        // 🔘 Indicadores de página (puntitos debajo del carrusel)
        // 🔘 Indicadores de página (puntitos debajo del carrusel)
        HorizontalPagerIndicator(
            pagerState = pagerState,
            modifier = Modifier.padding(8.dp),
            indicatorWidth = 3.dp,    // Ancho más pequeño
            indicatorHeight = 3.dp,   // Alto más pequeño
            spacing = 3.dp            // Espaciado entre puntos (opcional, también puedes reducirlo)
        )

    }
}
