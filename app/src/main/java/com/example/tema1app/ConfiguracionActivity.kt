package com.example.tema1app

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ConfiguracionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val spinnerTiempo = findViewById<Spinner>(R.id.spinnerTiempo)
        val btnEntrar = findViewById<Button>(R.id.btnEntrar)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.tiempos_spinner, // Este array lo crearemos en strings.xml
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTiempo.adapter = adapter

        btnEntrar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()

            if (nombre.isEmpty()) {
                Toast.makeText(this, "Por favor, introduce tu nombre", Toast.LENGTH_SHORT).show()
            } else {
                val tiempoSeleccionado = spinnerTiempo.selectedItem.toString()
                val tiempoEnSegundos = tiempoSeleccionado.split(" ")[0].toInt()

                val intent = Intent(this, MainActivity::class.java).apply {
                    putExtra("NOMBRE_USUARIO", nombre)
                    putExtra("TIEMPO_SELECCIONADO", tiempoEnSegundos)
                }
                startActivity(intent)
            }
        }
    }
}
