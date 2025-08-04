package com.example.weargatitospuzzle.utils

// 📦 Importaciones necesarias para manipular imágenes
import android.graphics.Bitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap

// 🧩 Función que extrae una pieza del rompecabezas a partir de una imagen, un índice y una dificultad
fun extractPiece(
    image: ImageBitmap,  // Imagen completa (el gatito que se va a dividir)
    index: Int,          // Índice de la pieza que queremos extraer (ej. 0, 1, 2...)
    difficulty: Int      // Nivel de dificultad (por ejemplo 3 → 3x3 piezas)
): ImageBitmap {

    // 📏 Escala fija para que todas las imágenes se ajusten y no generen errores al recortar
    val scaledSize = 400

    // 1️⃣ Convertir la imagen de Compose (ImageBitmap) a un Bitmap nativo de Android
    //    y escalarla a 400x400 píxeles para que el recorte sea uniforme
    val fullBitmap = Bitmap.createScaledBitmap(
        image.asAndroidBitmap(),
        scaledSize,
        scaledSize,
        true // true = suavizado al escalar
    )

    // 2️⃣ Calcular el tamaño de cada pieza y su posición en la cuadrícula
    val pieceSize = scaledSize / difficulty     // Tamaño de cada pieza
    val row = index / difficulty                // Fila de la pieza (ej. en 3x3 → index 4 → fila 1)
    val col = index % difficulty                // Columna de la pieza

    // 3️⃣ Recortar la pieza específica usando las coordenadas calculadas
    val cropped = Bitmap.createBitmap(
        fullBitmap,
        col * pieceSize, // X inicial
        row * pieceSize, // Y inicial
        pieceSize,       // Ancho
        pieceSize        // Alto
    )

    // 4️⃣ Convertir la pieza recortada de Bitmap a ImageBitmap para usarla en Compose
    return cropped.asImageBitmap()
}
