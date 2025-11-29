package com.example.tema1app

import android.os.Bundle
import android.os.SystemClock
import android.widget.Button
import android.widget.Chronometer
import androidx.appcompat.app.AppCompatActivity

class CronometroActivity : AppCompatActivity() {

    private lateinit var chronometer: Chronometer
    private var isRunning = false
    private var pauseOffset: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cronometro)

        chronometer = findViewById(R.id.chronometer)

        findViewById<Button>(R.id.btnIniciar).setOnClickListener {
            if (!isRunning) {
                chronometer.base = SystemClock.elapsedRealtime() - pauseOffset
                chronometer.start()
                isRunning = true
            }
        }

        findViewById<Button>(R.id.btnPausar).setOnClickListener {
            if (isRunning) {
                chronometer.stop()
                pauseOffset = SystemClock.elapsedRealtime() - chronometer.base
                isRunning = false
            }
        }

        findViewById<Button>(R.id.btnReiniciar).setOnClickListener {
            chronometer.base = SystemClock.elapsedRealtime()
            pauseOffset = 0
            if (isRunning) {
                chronometer.start()
            } else {
                chronometer.stop()
            }
        }

        findViewById<Button>(R.id.btnVolver).setOnClickListener {
            finish()
        }
    }
}