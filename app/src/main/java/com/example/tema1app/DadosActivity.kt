package com.example.tema1app

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class DadosActivity : AppCompatActivity() {

    private lateinit var imgDado1: ImageView
    private lateinit var imgDado2: ImageView
    private lateinit var imgDado3: ImageView
    private lateinit var tvSuma: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dados)

        imgDado1 = findViewById(R.id.imgDado1)
        imgDado2 = findViewById(R.id.imgDado2)
        imgDado3 = findViewById(R.id.imgDado3)
        tvSuma = findViewById(R.id.tvSuma)

        val btnTirar: Button = findViewById(R.id.btnTirar)
        btnTirar.setOnClickListener { tirarDados() }

        val btnVolver: Button = findViewById(R.id.btnVolver)
        btnVolver.setOnClickListener { finish() }
    }

    private fun tirarDados() {
        val num1 = Random.nextInt(1, 7)
        val num2 = Random.nextInt(1, 7)
        val num3 = Random.nextInt(1, 7)

        imgDado1.setImageResource(getDrawableForDado(num1))
        imgDado2.setImageResource(getDrawableForDado(num2))
        imgDado3.setImageResource(getDrawableForDado(num3))

        val suma = num1 + num2 + num3
        tvSuma.text = suma.toString()
    }

    private fun getDrawableForDado(numero: Int): Int {
        return when (numero) {
            1 -> R.drawable.dado1
            2 -> R.drawable.dado2
            3 -> R.drawable.dado3
            4 -> R.drawable.dado4
            5 -> R.drawable.dado5
            else -> R.drawable.dado6
        }
    }
}