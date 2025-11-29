package com.example.tema1app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nombreUsuario = intent.getStringExtra("NOMBRE_USUARIO") ?: "Usuario"
        val tiempoCarga = intent.getIntExtra("TIEMPO_CARGA", 2)

        val tvBienvenida: TextView = findViewById(R.id.tvBienvenida)
        val progressBar: ProgressBar = findViewById(R.id.progressBar)
        val menuContainer: GridLayout = findViewById(R.id.menuContainer)

        tvBienvenida.text = "Bienvenido, $nombreUsuario"

        // Simulación de carga
        progressBar.visibility = View.VISIBLE
        menuContainer.visibility = View.GONE

        Thread {
            try {
                Thread.sleep(tiempoCarga * 1000L)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
            runOnUiThread {
                progressBar.visibility = View.GONE
                menuContainer.visibility = View.VISIBLE
            }
        }.start()

        // Configuración de botones
        findViewById<ImageButton>(R.id.btnLlamada).setOnClickListener { 
            startActivity(Intent(Intent.ACTION_DIAL)) 
        }
        findViewById<ImageButton>(R.id.btnNavegador).setOnClickListener { 
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("http://www.google.com"))) 
        }
        findViewById<ImageButton>(R.id.btnEmail).setOnClickListener { 
            startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"))) 
        }
        findViewById<ImageButton>(R.id.btnCronometro).setOnClickListener { 
            startActivity(Intent(this, CronometroActivity::class.java)) 
        }
        findViewById<ImageButton>(R.id.btnDados).setOnClickListener { 
            startActivity(Intent(this, DadosActivity::class.java)) 
        }
        findViewById<ImageButton>(R.id.btnChistes).setOnClickListener { 
            startActivity(Intent(this, ChistesActivity::class.java)) 
        }
        findViewById<ImageButton>(R.id.btnConfiguracion).setOnClickListener { 
            finish() // Vuelve a la pantalla anterior
        }
    }
}