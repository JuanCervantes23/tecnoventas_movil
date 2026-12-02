package com.example.app_movil_tecnoventas.Modelo

import android.content.Context
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("tecnoventas_session", Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true; coerceInputValues = true }

    fun guardarCliente(cliente: dataCliente) {
        prefs.edit().putString("cliente_json", json.encodeToString(cliente)).apply()
    }

    fun obtenerCliente(): dataCliente? {
        val raw = prefs.getString("cliente_json", null) ?: return null
        return try {
            json.decodeFromString<dataCliente>(raw)
        } catch (e: Exception) {
            null
        }
    }

    fun haySesionActiva(): Boolean = obtenerCliente() != null

    fun cerrarSesion() {
        prefs.edit().remove("cliente_json").remove("favoritos_series").apply()
    }

    // ===================== Favoritos (caché local) =====================
    // Guarda los números de serie marcados como favoritos para pintar
    // la estrella amarilla al instante, sin esperar a la API.

    fun guardarSeriesFavoritas(series: Set<String>) {
        prefs.edit().putStringSet("favoritos_series", HashSet(series)).apply()
    }

    fun obtenerSeriesFavoritas(): Set<String> {
        return prefs.getStringSet("favoritos_series", emptySet())?.toSet() ?: emptySet()
    }

    fun esFavorito(noSerie: String): Boolean = obtenerSeriesFavoritas().contains(noSerie)

    fun actualizarFavoritoLocal(noSerie: String, esFavorito: Boolean, favoritosTotal: Int) {
        val series = obtenerSeriesFavoritas().toMutableSet()
        if (esFavorito) series.add(noSerie) else series.remove(noSerie)
        guardarSeriesFavoritas(series)

        val cliente = obtenerCliente() ?: return
        val favoritos = if (esFavorito) cliente.favoritos else cliente.favoritos.filter { it.noSerie != noSerie }
        guardarCliente(cliente.copy(favoritosTotal = favoritosTotal, favoritos = favoritos))
    }
}
