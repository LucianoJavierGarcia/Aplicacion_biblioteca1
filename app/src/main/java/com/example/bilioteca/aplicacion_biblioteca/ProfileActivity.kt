package com.example.bilioteca.aplicacion_biblioteca

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * Pantalla de perfil donde el usuario ve su email y puede cerrar sesión.
 */
class ProfileActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        sessionManager = SessionManager(this)

        val tvUserEmail = findViewById<TextView>(R.id.tvUserEmail)
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        // Botón para volver atrás
        btnBack.setOnClickListener {
            finish()
        }

        // Mostramos el email del usuario conectado
        tvUserEmail.text = sessionManager.getUserEmail() ?: "No identificado"

        btnLogout.setOnClickListener {
            // Cerramos la sesión y volvemos a la pantalla principal
            sessionManager.logout()
            finish() // Volvemos a HomeActivity
        }
    }
}