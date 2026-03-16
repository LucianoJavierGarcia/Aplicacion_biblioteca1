package com.example.bilioteca.aplicacion_biblioteca

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

/**
 * Pantalla de detalles que muestra la información completa del libro seleccionado.
 * 
 * NOTA PARA COMPAÑERO DE CONEXIÓN:
 * Esta pantalla recibe datos de HomeActivity mediante claves String en el Intent.
 * Si cambias las claves ("BOOK_TITLE", etc.) en HomeActivity, debes actualizarlas aquí.
 * En el futuro, el botón 'btnBorrow' debería enviar una petición POST al servidor.
 */
class DetailsActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager
    private lateinit var btnProfile: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        sessionManager = SessionManager(this)

        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvAuthor = findViewById<TextView>(R.id.tvDetailAuthor)
        val tvYear = findViewById<TextView>(R.id.tvDetailYear)
        val tvDescription = findViewById<TextView>(R.id.tvDetailDescription)
        val btnBorrow = findViewById<Button>(R.id.btnBorrow)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnProfile = findViewById(R.id.btnProfile)

        // Configurar botón de perfil
        updateProfileButton()
        btnProfile.setOnClickListener {
            if (sessionManager.isLoggedIn()) {
                startActivity(Intent(this, ProfileActivity::class.java))
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }

        // Botón atrás
        btnBack.setOnClickListener {
            finish()
        }

        // Recuperar datos pasados desde la pantalla anterior
        val title = intent.getStringExtra("BOOK_TITLE") ?: "Título desconocido"
        val author = intent.getStringExtra("BOOK_AUTHOR") ?: "Autor desconocido"
        val year = intent.getStringExtra("BOOK_YEAR") ?: "----"
        val description = intent.getStringExtra("BOOK_DESCRIPTION") ?: "Sin descripción disponible."

        tvTitle.text = title
        tvAuthor.text = author
        tvYear.text = getString(R.string.book_year_label, year)
        tvDescription.text = description

        // Lógica del botón de préstamo
        btnBorrow.setOnClickListener {
            if (sessionManager.isLoggedIn()) {
                // Si está logueado, se realiza la acción de préstamo
                Toast.makeText(this, "¡Has tomado prestado: $title!", Toast.LENGTH_LONG).show()
            } else {
                // Si no está logueado, redirigimos al Login
                Toast.makeText(this, getString(R.string.must_login), Toast.LENGTH_SHORT).show()
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun updateProfileButton() {
        if (sessionManager.isLoggedIn()) {
            btnProfile.text = "Perfil"
        } else {
            btnProfile.text = getString(R.string.btn_login)
        }
    }

    override fun onResume() {
        super.onResume()
        // Asegura que el botón de perfil se actualice si el estado de sesión cambia
        updateProfileButton()
    }
}