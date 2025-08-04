package com.example.weargatitospuzzle.utils

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import com.example.weargatitospuzzle.R

object SoundPlayer {
    private var soundPool: SoundPool? = null
    private var clickSoundId: Int = 0
    private var winSoundId: Int = 0
    private var popSoundId: Int = 0
    private var tictacSoundId: Int = 0        // 🔊 ID del sonido tic tac
    private var tictacStreamId: Int = 0       // 🎵 ID del stream que se puede detener
    private var initialized = false

    fun init(context: Context) {
        if (initialized) return

        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setAudioAttributes(audioAttributes)
            .setMaxStreams(4) // aumentamos a 4 por el loop adicional
            .build()

        clickSoundId = soundPool!!.load(context, R.raw.click, 1)
        winSoundId = soundPool!!.load(context, R.raw.win, 1)
        popSoundId = soundPool!!.load(context, R.raw.pop, 1)
        tictacSoundId = soundPool!!.load(context, R.raw.tictac, 1) // ✅ se carga sonido tic tac

        initialized = true
    }

    fun playClick() {
        soundPool?.play(clickSoundId, 1f, 1f, 1, 0, 1f)
    }

    fun playWin() {
        soundPool?.play(winSoundId, 1f, 1f, 1, 0, 1f)
    }

    fun playPop() {
        soundPool?.play(popSoundId, 1f, 1f, 1, 0, 1f)
    }

    fun playTicTacLoop() {
        // 🔁 Reproduce el sonido tic tac en bucle con volumen bajo
        tictacStreamId = soundPool?.play(tictacSoundId, 0.3f, 0.3f, 1, -1, 1f) ?: 0
    }

    fun stopTicTac() {
        // 🛑 Detiene el loop si estaba sonando
        soundPool?.stop(tictacStreamId)
    }

    fun release() {
        soundPool?.release()
        soundPool = null
        initialized = false
    }
}
