package com.example.tema1app

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ChistesActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var tvChiste: TextView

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

        tvChiste = findViewById(R.id.tvChiste)
        tts = TextToSpeech(this, this)

        findViewById<Button>(R.id.btnContarChiste).setOnClickListener { contarChiste() }
        findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
    }

    private fun contarChiste() {
        val chiste = chistes.random()
        tvChiste.text = chiste
        tts.speak(chiste, TextToSpeech.QUEUE_FLUSH, null, "")
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.forLanguageTag("es-ES")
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