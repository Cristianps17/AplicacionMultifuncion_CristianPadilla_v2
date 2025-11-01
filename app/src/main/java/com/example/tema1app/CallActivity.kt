package com.example.tema1app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CallActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_call)

        val etPhoneNumber = findViewById<EditText>(R.id.etPhoneNumber)
        val btnMakeCall = findViewById<Button>(R.id.btnMakeCall)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Cargar el número por defecto
        val prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)
        val defaultPhone = prefs.getString("default_phone", "")
        etPhoneNumber.setText(defaultPhone)

        btnMakeCall.setOnClickListener {
            val number = etPhoneNumber.text.toString().trim()
            if (number.isEmpty()) {
                Toast.makeText(this, "Introduce un número válido", Toast.LENGTH_SHORT).show()
            } else {
                val dialIntent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$number")
                }
                if (dialIntent.resolveActivity(packageManager) != null) {
                    startActivity(dialIntent)
                } else {
                    Toast.makeText(this, "No hay aplicación de teléfono instalada", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
