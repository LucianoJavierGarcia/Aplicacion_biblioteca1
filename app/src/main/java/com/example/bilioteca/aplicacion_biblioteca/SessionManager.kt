package com.example.bilioteca.aplicacion_biblioteca

import android.content.Context
import android.content.SharedPreferences

/**
 * NOTA PARA EL EQUIPO:
 * Este componente gestiona la sesión del usuario de forma local.
 * - 'login(email)': Guarda el email tras una validación exitosa del servidor.
 * - 'isLoggedIn()': Las pantallas consultan esto para mostrar "Perfil" o "Login".
 * - PRECAUCIÓN: No cambiar las claves de SharedPreferences sin actualizar todas las Activities.
 */
class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    fun login(email: String) {
        prefs.edit().putString("user_email", email).apply()
    }

    fun logout() {
        prefs.edit().clear().apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getString("user_email", null) != null
    }

    fun getUserEmail(): String? {
        return prefs.getString("user_email", null)
    }
}