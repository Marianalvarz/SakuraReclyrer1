package com.example.sakurarecycler

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class PantallaPrincipal : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.pantalla_principal)

        val btnSakura: Button = findViewById(R.id.btnSakura)
        val btnSyaoran: Button = findViewById(R.id.btnSyaoran)


        btnSakura.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        btnSyaoran.setOnClickListener {
            val intent = Intent(this, PantallaSyaoran::class.java)
            startActivity(intent)
        }
    }
}
