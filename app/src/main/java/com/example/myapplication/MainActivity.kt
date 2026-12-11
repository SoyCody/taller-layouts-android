package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        saludar()
        irVentanaHome()
    }

    // Función que permite saludar en el layout
    private fun saludar() {
        val btnSaludar = findViewById<Button>(R.id.btn_saludar)
        val tvSaludo = findViewById<TextView>(R.id.tv_saludo)
        btnSaludar.setOnClickListener {
            tvSaludo.text = getString(R.string.mensaje_saludo)
        }
    }

    // Abre la pantalla Home2 al pulsar el boton
    private fun irVentanaHome() {
        val btnIrHome = findViewById<Button>(R.id.btn_ir_home)
        btnIrHome.setOnClickListener {
            val irHome = Intent(this, Home2::class.java)
            startActivity(irHome)
        }
    }
}
