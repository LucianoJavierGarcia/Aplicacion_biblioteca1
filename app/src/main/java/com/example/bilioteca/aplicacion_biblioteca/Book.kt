package com.example.bilioteca.aplicacion_biblioteca

/**
 * NOTA PARA EL EQUIPO DE BACK-END:
 * Esta clase define la estructura de datos que el frontend espera recibir del servidor.
 * - 'id': Identificador único para cada libro.
 * - 'title' y 'author': Cadenas de texto para mostrar directamente.
 * - 'year': Cadena de texto (ej. "2024").
 * - 'description': Texto largo para la ficha de detalles.
 * - 'isAvailable': Booleano que controla si mostramos el estado como "Disponible" o "No disponible".
 */
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val year: String,
    val description: String,
    val isAvailable: Boolean = true
)