package com.example.tema1app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tiempoEspera = intent.getIntExtra("TIEMPO_ESPERA", 1)
        val nombreUsuario = intent.getStringExtra("NOMBRE_USUARIO") ?: "Usuario"

        val tvTitle: TextView? = findViewById(R.id.tvTitle)
        tvTitle?.text = "Bienvenido, $nombreUsuario"

        val progressBar: ProgressBar = findViewById(R.id.progressBar)
        val menuContainer: GridLayout = findViewById(R.id.menuContainer)

        progressBar.visibility = View.GONE
        menuContainer.visibility = View.VISIBLE

        findViewById<MaterialCardView>(R.id.cardLlamada).setOnClickListener {
            startActivity(Intent(Intent.ACTION_DIAL))
        }
        findViewById<MaterialCardView>(R.id.cardNavegador).setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("http://www.google.com")))
        }
        findViewById<MaterialCardView>(R.id.cardEmail).setOnClickListener {
            startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:")))
        }
        findViewById<MaterialCardView>(R.id.cardDados).setOnClickListener {
            startActivity(Intent(this, DadosActivity::class.java))
        }
        findViewById<MaterialCardView>(R.id.cardTemporizador).setOnClickListener {
            startActivity(Intent(this, TemporizadorActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.cardChistes).setOnClickListener {
            val intent = Intent(this, ChistesActivity::class.java)
            intent.putExtra("TIEMPO_ESPERA", tiempoEspera)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnConfiguracion).setOnClickListener {
            val intent = Intent(this, ConfiguracionActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}