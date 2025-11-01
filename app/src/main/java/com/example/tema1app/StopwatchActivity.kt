package com.example.tema1app

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class StopwatchActivity : AppCompatActivity() {

    private lateinit var tvTimer: TextView
    private lateinit var btnStart: Button
    private lateinit var btnStop: Button
    private lateinit var btnReset: Button
    private lateinit var btnExit: Button

    private var countDownTimer: CountDownTimer? = null
    private var remainingMs: Long = DURATION_MS
    private var running = false

    companion object {
        private const val DURATION_MS = 120_000L
        private const val KEY_REMAINING = "key_remaining"
        private const val KEY_RUNNING = "key_running"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stopwatch)

        tvTimer = findViewById(R.id.tvTimer)
        btnStart = findViewById(R.id.btnStart)
        btnStop = findViewById(R.id.btnStop)
        btnReset = findViewById(R.id.btnReset)
        btnExit = findViewById(R.id.btnExit)

        savedInstanceState?.let {
            remainingMs = it.getLong(KEY_REMAINING, DURATION_MS)
            running = it.getBoolean(KEY_RUNNING, false)
        }

        updateTimerText()

        btnStart.setOnClickListener {
            startTimer(remainingMs)
        }

        btnStop.setOnClickListener {
            stopTimer()
        }

        btnReset.setOnClickListener {
            resetTimer()
        }

        btnExit.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }
    }

    private fun startTimer(ms: Long) {
        countDownTimer?.cancel()
        countDownTimer = object : CountDownTimer(ms, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                remainingMs = millisUntilFinished
                updateTimerText()
            }

            override fun onFinish() {
                remainingMs = 0
                running = false
                updateTimerText()
                Toast.makeText(this@StopwatchActivity, "Temporizador: 2 minutos completados", Toast.LENGTH_SHORT).show()
            }
        }.start()
        running = true
    }

    private fun stopTimer() {
        countDownTimer?.cancel()
        running = false
    }

    private fun resetTimer() {
        countDownTimer?.cancel()
        remainingMs = DURATION_MS
        running = false
        updateTimerText()
    }

    private fun updateTimerText() {
        val secondsTotal = (remainingMs / 1000).coerceAtLeast(0)
        val minutes = secondsTotal / 60
        val seconds = secondsTotal % 60
        tvTimer.text = String.format("%02d:%02d", minutes, seconds)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putLong(KEY_REMAINING, remainingMs)
        outState.putBoolean(KEY_RUNNING, running)
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}
