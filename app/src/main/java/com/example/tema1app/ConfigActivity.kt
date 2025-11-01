package com.example.tema1app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConfigActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_config)

        val etUserName = findViewById<EditText>(R.id.etUserName)
        val etDefaultPhoneNumber = findViewById<EditText>(R.id.etDefaultPhoneNumber)
        val switchNotifications = findViewById<Switch>(R.id.switchNotifications)
        val btnSave = findViewById<Button>(R.id.btnSaveConfig)
        val btnBack = findViewById<Button>(R.id.btnBackConfig)

        val prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)
        etUserName.setText(prefs.getString("user_name", "" ))
        etDefaultPhoneNumber.setText(prefs.getString("default_phone", ""))
        switchNotifications.isChecked = prefs.getBoolean("notifications_enabled", false)

        btnSave.setOnClickListener {
            val name = etUserName.text.toString().trim()
            val phone = etDefaultPhoneNumber.text.toString().trim()
            prefs.edit()
                .putString("user_name", name)
                .putString("default_phone", phone)
                .putBoolean("notifications_enabled", switchNotifications.isChecked)
                .apply()
            Toast.makeText(this, "Configuración guardada", Toast.LENGTH_SHORT).show()
            finish()
        }

        btnBack.setOnClickListener { finish() }

    }
}
