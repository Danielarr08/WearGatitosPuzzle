package com.example.weargatitospuzzle.presentation.screens

import android.graphics.BitmapFactory
import androidx.compose.runtime.*
import androidx.navigation.NavController
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import kotlinx.coroutines.delay
import com.example.weargatitospuzzle.utils.SoundPlayer
import com.example.weargatitospuzzle.utils.extractPiece
import androidx.compose.animation.*
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import java.util.concurrent.TimeUnit

@Composable
fun PuzzleScreen(imageId: Int, difficulty: Int, navController: NavController) {

    val context = LocalContext.current
    val imageBitmap = remember(imageId) {
        BitmapFactory.decodeResource(context.resources, imageId)?.asImageBitmap()
            ?: ImageBitmap(1, 1)
    }

    if (imageBitmap.width == 1 && imageBitmap.height == 1) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("❌ Imagen no encontrada", color = Color.Red)
        }
        return
    }

    val total = difficulty * difficulty
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    var puzzleState by remember { mutableStateOf((0 until total).shuffled()) }
    var moveCount by remember { mutableStateOf(0) }
    var elapsedTime by remember { mutableStateOf(0L) }

    val isCompleted = puzzleState == (0 until total).toList()
    var showWin by remember { mutableStateOf(false) }

    // ⏱️ Iniciar conteo de tiempo solo si el puzzle no se ha completado
    LaunchedEffect(!isCompleted) {
        while (!isCompleted) {
            delay(1000)
            elapsedTime++
        }
    }

    // 🔊 Iniciar el sonido tic tac al entrar a la pantalla
    LaunchedEffect(Unit) {
        SoundPlayer.playTicTacLoop()
    }

    // 🎉 Al ganar: detener tic tac, mostrar mensaje, volver al menú
    LaunchedEffect(isCompleted) {
        if (isCompleted) {
            SoundPlayer.stopTicTac()
            SoundPlayer.playWin()
            showWin = true
            delay(3000)
            moveCount = 0
            elapsedTime = 0
            navController.navigate("main")
        }
    }

    val timeFormatted = String.format(
        "%02d:%02d",
        TimeUnit.SECONDS.toMinutes(elapsedTime),
        elapsedTime % 60
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "⏱️ $timeFormatted   🎯 $moveCount mov",
                style = MaterialTheme.typography.caption2,
                color = MaterialTheme.colors.onBackground,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            BoxWithConstraints(
                modifier = Modifier
                    .size(160.dp)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                val screenWidth = maxWidth

                val pieceSize = when (difficulty) {
                    3 -> screenWidth / 3 - 6.dp
                    4 -> screenWidth / 4 - 4.dp
                    5 -> screenWidth / 5 - 4.dp
                    6 -> screenWidth / 6 - 3.dp
                    7 -> screenWidth / 7 - 3.dp
                    else -> screenWidth / 8 - 2.dp
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.wrapContentSize()
                ) {
                    for (row in 0 until difficulty) {
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.wrapContentSize()
                        ) {
                            for (col in 0 until difficulty) {
                                val index = row * difficulty + col
                                val pieceIndex = puzzleState[index]

                                val pieceBitmap = remember(pieceIndex) {
                                    extractPiece(imageBitmap, pieceIndex, difficulty)
                                }

                                val isCorrect = pieceIndex == index
                                val borderColor = if (isCorrect) Color(0xFF4CAF50) else Color.LightGray

                                Image(
                                    bitmap = pieceBitmap,
                                    contentDescription = "pieza del puzzle",
                                    modifier = Modifier
                                        .size(pieceSize)
                                        .border(1.5.dp, borderColor)
                                        .clickable {
                                            if (selectedIndex == null) {
                                                selectedIndex = index
                                            } else {
                                                val newPuzzle = puzzleState.toMutableList()
                                                val temp = newPuzzle[index]
                                                newPuzzle[index] = newPuzzle[selectedIndex!!]
                                                newPuzzle[selectedIndex!!] = temp
                                                puzzleState = newPuzzle
                                                selectedIndex = null
                                                moveCount++
                                                SoundPlayer.playClick()
                                            }
                                        }
                                )
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = showWin,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
            modifier = Modifier.align(Alignment.Center)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White.copy(alpha = 0.95f))
                    .padding(24.dp)
            ) {
                Text("🎉 ¡Felicidades!", color = Color(0xFF4CAF50))
            }
        }
    }

    // 🧹 Detiene tic tac si el usuario abandona el puzzle sin completar
    DisposableEffect(Unit) {
        onDispose {
            SoundPlayer.stopTicTac()
        }
    }
}
