package com.example.tema1app

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.concurrent.TimeUnit

class TemporizadorActivity : AppCompatActivity() {

    private lateinit var tvCountdown: TextView
    private lateinit var btnStart: Button
    private lateinit var btnReset: Button

    private var countDownTimer: CountDownTimer? = null
    private var timeLeftInMillis: Long = 120000 // 2 minutos en milisegundos
    private var isTimerRunning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_temporizador)
        supportActionBar?.title = "Temporizador de 2 Minutos"

        tvCountdown = findViewById(R.id.tv_countdown)
        btnStart = findViewById(R.id.btn_start)
        btnReset = findViewById(R.id.btn_reset)

        findViewById<Button>(R.id.btn_volver).setOnClickListener { finish() }

        btnStart.setOnClickListener {
            if (isTimerRunning) {
                pauseTimer()
            } else {
                startTimer()
            }
        }

        btnReset.setOnClickListener {
            resetTimer()
        }

        updateCountdownText()
    }

    private fun startTimer() {
        countDownTimer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateCountdownText()
            }

            override fun onFinish() {
                isTimerRunning = false
                btnStart.text = "INICIAR"
                timeLeftInMillis = 0 // Asegurarse de que sea 0
                updateCountdownText() // Actualiza a 00:00
                Toast.makeText(this@TemporizadorActivity, "¡Tiempo!", Toast.LENGTH_SHORT).show()
            }
        }.start()

        isTimerRunning = true
        btnStart.text = "PAUSAR"
    }

    private fun pauseTimer() {
        countDownTimer?.cancel()
        isTimerRunning = false
        btnStart.text = "INICIAR"
    }

    private fun resetTimer() {
        pauseTimer() // Detiene el temporizador si está corriendo
        timeLeftInMillis = 120000 // Restaura el tiempo a 2 minutos
        updateCountdownText()
    }

    private fun updateCountdownText() {
        val minutes = TimeUnit.MILLISECONDS.toMinutes(timeLeftInMillis)
        val seconds = TimeUnit.MILLISECONDS.toSeconds(timeLeftInMillis) - TimeUnit.MINUTES.toSeconds(minutes)
        val timeFormatted = String.format("%02d:%02d", minutes, seconds)
        tvCountdown.text = timeFormatted
    }

    override fun onDestroy() {
        super.onDestroy()
        // Es una buena práctica cancelar el timer si la actividad se destruye para evitar memory leaks
        countDownTimer?.cancel()
    }
}