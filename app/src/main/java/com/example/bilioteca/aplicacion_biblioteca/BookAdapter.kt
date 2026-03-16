package com.example.bilioteca.aplicacion_biblioteca

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * El Adaptador es el encargado de conectar nuestros datos (la lista de libros)
 * con la vista (el RecyclerView en el diseño).
 * 
 * @param books Lista de objetos de tipo Book que queremos mostrar.
 * @param onItemClick Función que se ejecutará cuando el usuario pulse sobre un libro.
 */
class BookAdapter(
    private val books: List<Book>,
    private val onItemClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    /**
     * El ViewHolder es como una "caja" que contiene las vistas de un solo elemento de la lista.
     */
    class BookViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvBookTitle)
        val tvAuthor: TextView = view.findViewById(R.id.tvBookAuthor)
        val tvStatus: TextView = view.findViewById(R.id.tvBookStatus)
        val ivCover: View = view.findViewById(R.id.ivBookCover)
    }

    /**
     * Este método se llama cuando el RecyclerView necesita crear una nueva "caja" (ViewHolder).
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    /**
     * Este método asocia los datos de un libro específico con los elementos visuales de la "caja".
     */
    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]
        holder.tvTitle.text = book.title
        holder.tvAuthor.text = book.author
        holder.tvStatus.text = if (book.isAvailable) "Disponible" else "No disponible"
        
        // Configuramos el click para que cuando se pulse el libro, se ejecute la acción
        holder.itemView.setOnClickListener {
            onItemClick(book)
        }
    }

    /**
     * Indica cuántos elementos hay en total en la lista.
     */
    override fun getItemCount() = books.size
}