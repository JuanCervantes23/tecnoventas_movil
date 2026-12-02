package com.example.app_movil_tecnoventas.Modelo

import android.content.Context
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class BolsaManager(context: Context) {
    private val prefs = context.getSharedPreferences("tecnoventas_bolsa", Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true; coerceInputValues = true }

    fun obtenerItems(): MutableList<dataItemBolsa> {
        val raw = prefs.getString("items_json", null) ?: return mutableListOf()
        return try {
            json.decodeFromString<List<dataItemBolsa>>(raw).toMutableList()
        } catch (e: Exception) {
            mutableListOf()
        }
    }

    private fun guardarItems(lista: List<dataItemBolsa>) {
        prefs.edit().putString("items_json", json.encodeToString(lista)).apply()
    }

    fun agregarProducto(nuevo: dataItemBolsa): Boolean {
        val lista = obtenerItems()
        val existente = lista.find { it.noSerie == nuevo.noSerie }
        if (existente != null) {
            if (existente.cantidad + nuevo.cantidad > existente.stock) return false
            existente.cantidad += nuevo.cantidad
        } else {
            if (nuevo.stock <= 0) return false
            lista.add(nuevo)
        }
        guardarItems(lista)
        return true
    }

    fun actualizarCantidad(noSerie: String, nuevaCantidad: Int) {
        val lista = obtenerItems()
        val item = lista.find { it.noSerie == noSerie } ?: return
        if (nuevaCantidad <= 0) {
            lista.remove(item)
        } else if (nuevaCantidad <= item.stock) {
            item.cantidad = nuevaCantidad
        }
        guardarItems(lista)
    }

    fun eliminarProducto(noSerie: String) {
        val lista = obtenerItems()
        lista.removeAll { it.noSerie == noSerie }
        guardarItems(lista)
    }

    fun limpiarBolsa() {
        prefs.edit().remove("items_json").apply()
    }

    fun totalArticulos(): Int = obtenerItems().sumOf { it.cantidad }

    fun totalPagar(): Double = obtenerItems().sumOf { it.subtotal() }
}
