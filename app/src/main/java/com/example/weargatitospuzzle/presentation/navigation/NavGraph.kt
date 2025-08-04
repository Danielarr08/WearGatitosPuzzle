package com.example.weargatitospuzzle.presentation.navigation

// Importa los componentes necesarios de Jetpack Compose y Navigation
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

// Importa todas las pantallas (MainScreen, ImageCarouselScreen, etc.)
import com.example.weargatitospuzzle.presentation.screens.*

@Composable
fun AppNavGraph(navController: NavHostController) {

    // Define el contenedor de navegación de Compose
    // `startDestination = "main"` indica que la pantalla principal será la de inicio
    NavHost(navController, startDestination = "main") {

        // 🔹 Pantalla principal de la app
        composable("main") {
            MainScreen(navController)
        }

        // 🔹 Pantalla de selección de imagen (carrusel con los gatitos)
        composable("image_selection") {
            ImageCarouselScreen(navController)
        }

        // 🔹 Pantalla para seleccionar dificultad después de elegir una imagen
        // El {imageId} se recibe desde la navegación previa y se convierte a Int
        composable("difficulty_selection/{imageId}") {
            val imageId = it.arguments?.getString("imageId")?.toInt()!!
            DifficultyScreen(navController, imageId)
        }

        // 🔹 Pantalla del rompecabezas: recibe ID de imagen y nivel de dificultad
        composable("puzzle/{imageId}/{difficulty}") {
            val imageId = it.arguments?.getString("imageId")?.toInt()!!
            val difficulty = it.arguments?.getString("difficulty")?.toInt()!!
            PuzzleScreen(imageId, difficulty, navController)
        }
    }
}
