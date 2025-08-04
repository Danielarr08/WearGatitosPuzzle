package com.example.weargatitospuzzle.presentation

// 📦 Importaciones necesarias para Compose y navegación
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.weargatitospuzzle.presentation.navigation.AppNavGraph
import com.example.weargatitospuzzle.presentation.theme.WearGatitosPuzzleTheme
import com.example.weargatitospuzzle.utils.SoundPlayer

// 🚀 Esta es la clase principal de tu aplicación Wear OS
// Se ejecuta al iniciar la app en el reloj
class MainActivity : ComponentActivity() {

    // Este método se llama automáticamente al iniciar la actividad
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔊 Inicializa el reproductor de sonidos (carga los archivos .mp3 en memoria)
        SoundPlayer.init(this)

        // 🖼️ Aquí se configura toda la interfaz gráfica de la app usando Jetpack Compose
        setContent {

            // 🎨 Se aplica el tema personalizado (colores verde y blanco)
            WearGatitosPuzzleTheme {

                // 🎯 Crea el controlador de navegación (permite moverse entre pantallas)
                val navController = rememberNavController()

                // 📦 Llama al grafo de navegación donde defines todas tus rutas (pantallas)
                AppNavGraph(navController)
            }
        }
    }
}
