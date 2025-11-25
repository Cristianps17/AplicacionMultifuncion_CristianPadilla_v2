package com.example.tema1app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TableLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val loading = findViewById<ProgressBar>(R.id.loading)
        val menu = findViewById<TableLayout>(R.id.menu)

        val nombre = intent.getStringExtra("NOMBRE_USUARIO") ?: ""
        val tiempo = intent.getIntExtra("TIEMPO_SELECCIONADO", 2)

        loading.visibility = View.VISIBLE
        menu.visibility = View.GONE

        Thread(Runnable {
            try {
                Thread.sleep(tiempo * 1000L)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
            runOnUiThread {
                loading.visibility = View.GONE
                menu.visibility = View.VISIBLE
            }
        }).start()

        val btnLlamada: ImageButton = findViewById(R.id.btnLlamada)
        btnLlamada.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            startActivity(intent)
        }

        val btnNavegador: ImageButton = findViewById(R.id.btnNavegador)
        btnNavegador.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(intent)
        }

        val btnCartas: ImageButton = findViewById(R.id.btnCartas)
        btnCartas.setOnClickListener {
            val intent = Intent(this, CartasActivity::class.java)
            startActivity(intent)
        }

        val btnChistes: ImageButton = findViewById(R.id.btnChistes)
        btnChistes.setOnClickListener {
            val intent = Intent(this, ChistesActivity::class.java)
            startActivity(intent)
        }
    }
}
