package com.example.tema1app

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConfiguracionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        val etNombre: EditText = findViewById(R.id.etNombre)
        val spTiempo: Spinner = findViewById(R.id.spTiempo)
        val btnEntrar: Button = findViewById(R.id.btnEntrar)

        // Configurar Spinner
        val tiempos = arrayOf("1s", "2s", "3s")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, tiempos)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spTiempo.adapter = adapter

        btnEntrar.setOnClickListener {
            val nombre = etNombre.text.toString()
            if (nombre.trim().isEmpty()) {
                Toast.makeText(this, "Por favor, introduce un nombre", Toast.LENGTH_SHORT).show()
            } else {
                val tiempoSeleccionado = spTiempo.selectedItem.toString().replace("s", "").toInt()
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("NOMBRE_USUARIO", nombre)
                intent.putExtra("TIEMPO_CARGA", tiempoSeleccionado)
                startActivity(intent)
            }
        }
    }
}