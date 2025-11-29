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
    private lateinit var btnContarChiste: Button

    private val chistes = listOf(
        "¿Qué le dice un pez a otro? ¡Nada!",
        "¿Por qué los pájaros no usan Facebook? Porque ya tienen Twitter.",
        "¿Cuál es el último animal que subió al arca de Noé? El del-fin.",
        "¿Cómo se dice pañuelo en japonés? Saka-moko.",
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
        btnContarChiste = findViewById(R.id.btnContarChiste)

        tts = TextToSpeech(this, this)

        btnContarChiste.setOnClickListener {
            val chiste = chistes.random()
            tvChiste.text = chiste
            tts.speak(chiste, TextToSpeech.QUEUE_FLUSH, null, "")
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(Locale("es", "ES"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Manejar error de idioma
            }
        } else {
            // Manejar error de inicialización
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