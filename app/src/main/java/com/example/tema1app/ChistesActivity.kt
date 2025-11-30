package com.example.tema1app

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ChistesActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var tvChiste: TextView
    private lateinit var btnContar: Button
    private var tiempoEspera: Int = 1

    private val chistes = listOf(
        "¿Qué le dice un pez a otro? ¡Nada!",
        "¿Por qué los pájaros no usan Facebook? Porque ya tienen Twitter.",
        "¿Cuál es el último animal que subió al arca de Noé? El del-fin.",
        "¿Qué le dice un semáforo a otro? ¡No me mires, que me estoy cambiando!",
        "Si se muere una pulga, ¿a dónde va? Al pulgatorio.",
        "¿Qué hace una abeja en el gimnasio? ¡Zum-ba!",
        "¿Cómo estornuda un tomate? ¡Keeeétchup!",
        "¿Qué le dice un jaguar a otro? Jaguar you.",
        "¿Por qué el libro de matemáticas se suicidó? Porque tenía demasiados problemas.",
        "¿Cuál es el café más peligroso del mundo? El ex-preso."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chistes)

        tiempoEspera = intent.getIntExtra("TIEMPO_ESPERA", 1)

        tvChiste = findViewById(R.id.tvChiste)
        btnContar = findViewById(R.id.btnContarChiste)
        tts = TextToSpeech(this, this)

        btnContar.setOnClickListener {
            contarChisteConEspera()
        }

        findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
    }

    private fun contarChisteConEspera() {
        btnContar.isEnabled = false
        btnContar.text = "Pensando chiste..."
        tvChiste.text = "..."

        Thread {
            try {
                Thread.sleep(tiempoEspera * 1000L)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }

            runOnUiThread {
                val chiste = chistes.random()
                tvChiste.text = chiste

                if (::tts.isInitialized) {
                    tts.speak(chiste, TextToSpeech.QUEUE_FLUSH, null, "")
                }

                btnContar.isEnabled = true
                btnContar.text = "CONTAR CHISTE"
            }
        }.start()
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(Locale.forLanguageTag("es-ES"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Toast.makeText(this, "Idioma no soportado", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Fallo al inicializar TTS", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}