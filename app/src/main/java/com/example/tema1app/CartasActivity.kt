package com.example.tema1app

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cartas)

        val btnSacarCarta: Button = findViewById(R.id.btnSacarCarta)
        val imgResultado: ImageView = findViewById(R.id.imgResultado)

        btnSacarCarta.setOnClickListener {
            val numero = (1..10).random()

            when (numero) {
                1 -> imgResultado.setBackgroundColor(Color.RED)
                2 -> imgResultado.setBackgroundColor(Color.BLUE)
                3 -> imgResultado.setBackgroundColor(Color.GREEN)
                4 -> imgResultado.setBackgroundColor(Color.YELLOW)
                5 -> imgResultado.setBackgroundColor(Color.CYAN)
                6 -> imgResultado.setImageResource(android.R.drawable.ic_dialog_alert)
                7 -> imgResultado.setImageResource(android.R.drawable.ic_dialog_email)
                8 -> imgResultado.setImageResource(android.R.drawable.ic_dialog_info)
                9 -> imgResultado.setImageResource(android.R.drawable.ic_dialog_map)
                10 -> imgResultado.setImageResource(android.R.drawable.ic_menu_send)
            }

            Toast.makeText(this, "Ha salido el número $numero", Toast.LENGTH_SHORT).show()
        }
    }
}