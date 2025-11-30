package com.example.tema1app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class ConfiguracionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        val etNombre: EditText = findViewById(R.id.etNombre)
        val spTiempo: Spinner = findViewById(R.id.spTiempo)
        val btnEntrar: Button = findViewById(R.id.btnEntrar)
        val rgModo: RadioGroup = findViewById(R.id.rgModo)
        val cbTerminos: CheckBox = findViewById(R.id.cbTerminos)

        val tiempos = arrayOf("1s", "2s", "3s")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, tiempos)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spTiempo.adapter = adapter

        btnEntrar.setOnClickListener {
            val nombre = etNombre.text.toString()

            val selectedId = rgModo.checkedRadioButtonId
            if (selectedId != -1) {
                val radioButton: View = findViewById(selectedId)
                val idx = rgModo.indexOfChild(radioButton)
                if (idx == 1) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                } else {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                }
            }

            if (nombre.trim().isEmpty()) {
                Toast.makeText(this, "Por favor, introduce un nombre", Toast.LENGTH_SHORT).show()
            } else if (!cbTerminos.isChecked) {
                Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            } else {
                val tiempoSeleccionado = spTiempo.selectedItem.toString().replace("s", "").toInt()
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("NOMBRE_USUARIO", nombre)
                intent.putExtra("TIEMPO_ESPERA", tiempoSeleccionado)
                startActivity(intent)
            }
        }
    }
}