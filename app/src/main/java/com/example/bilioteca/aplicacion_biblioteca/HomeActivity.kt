package com.example.bilioteca.aplicacion_biblioteca

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

/**
 * Pantalla principal que muestra el catálogo de libros.
 */
class    HomeActivity : AppCompatActivity() {

    private val fullBookList = listOf(
        Book(1, "Don Quijote", "Miguel de Cervantes", "1605", "Una de las obras más destacadas de la literatura española."),
        Book(2, "Cien años de soledad", "Gabriel García Márquez", "1967", "Una obra maestra del realismo mágico."),
        Book(3, "El principito", "Antoine de Saint-Exupéry", "1943", "Un cuento poético que trata sobre la vida y la amistad."),
        Book(4, "1984", "George Orwell", "1949", "Una novela distópica sobre un futuro vigilado."),
        Book(5, "El Hobbit", "J.R.R. Tolkien", "1937", "Una gran aventura en un mundo de fantasía.")
    )

    private var displayedBooks = fullBookList.toMutableList()
    private lateinit var adapter: BookAdapter
    private lateinit var sessionManager: SessionManager
    private lateinit var btnProfile: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        sessionManager = SessionManager(this)

        val rvBooks = findViewById<RecyclerView>(R.id.rvBooks)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        btnProfile = findViewById(R.id.btnProfile)

        // Configurar el botón de perfil/login según el estado de la sesión
        updateProfileButton()

        btnProfile.setOnClickListener {
            if (sessionManager.isLoggedIn()) {
                // Si está logueado, ir al perfil
                startActivity(Intent(this, ProfileActivity::class.java))
            } else {
                // Si no, ir al login
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }

        rvBooks.layoutManager = LinearLayoutManager(this)
        adapter = BookAdapter(displayedBooks) { book ->
            openDetails(book)
        }
        rvBooks.adapter = adapter

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { filterBooks(s.toString()) }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    /**
     * Actualiza el texto del botón dependiendo de si hay sesión iniciada o no.
     */
    private fun updateProfileButton() {
        if (sessionManager.isLoggedIn()) {
            btnProfile.text = "Perfil" // O el nombre del usuario si lo prefieres
        } else {
            btnProfile.text = getString(R.string.btn_login)
        }
    }

    override fun onResume() {
        super.onResume()
        // Actualizamos el botón cada vez que volvemos a esta pantalla
        updateProfileButton()
    }

    private fun filterBooks(query: String) {
        displayedBooks.clear()
        if (query.isEmpty()) {
            displayedBooks.addAll(fullBookList)
        } else {
            val filteredList = fullBookList.filter {
                it.title.contains(query, ignoreCase = true) || it.author.contains(query, ignoreCase = true)
            }
            displayedBooks.addAll(filteredList)
        }
        adapter.notifyDataSetChanged()
    }

    private fun openDetails(book: Book) {
        val intent = Intent(this, DetailsActivity::class.java).apply {
            putExtra("BOOK_TITLE", book.title)
            putExtra("BOOK_AUTHOR", book.author)
            putExtra("BOOK_YEAR", book.year)
            putExtra("BOOK_DESCRIPTION", book.description)
        }
        startActivity(intent)
    }
}