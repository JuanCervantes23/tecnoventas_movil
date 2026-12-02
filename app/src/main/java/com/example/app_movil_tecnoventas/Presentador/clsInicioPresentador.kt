package com.example.app_movil_tecnoventas.Presentador

import com.example.app_movil_tecnoventas.Modelo.ErrorParser
import com.example.app_movil_tecnoventas.Modelo.SessionManager
import com.example.app_movil_tecnoventas.Modelo.clsTiendaModelo
import com.example.app_movil_tecnoventas.Vista.MainActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class clsInicioPresentador(private val vista: MainActivity) {
    private val modelo = clsTiendaModelo()
    private val sessionManager = SessionManager(vista)

    fun cargarInicio() {
        vista.mostrarCargando(true)
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val productos = modelo.listarProductos()
                vista.mostrarProductosInicio(productos)
            } catch (e: Exception) {
                vista.mostrarError(ErrorParser.obtenerMensaje(e))
            } finally {
                vista.mostrarCargando(false)
            }
        }
    }

    // Pinta las estrellas con la caché local y luego sincroniza con la API
    fun cargarFavoritos() {
        val cliente = sessionManager.obtenerCliente() ?: return
        vista.mostrarFavoritos(sessionManager.obtenerSeriesFavoritas())
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val series = modelo.obtenerSeriesFavoritas(cliente.id)
                if (series != null) {
                    sessionManager.guardarSeriesFavoritas(series)
                    vista.mostrarFavoritos(series)
                }
            } catch (e: Exception) {
                // Se conservan las estrellas de la caché local
            }
        }
    }

    fun alternarFavorito(noSerie: String) {
        val cliente = sessionManager.obtenerCliente()
        if (cliente == null) {
            vista.marcarFavorito(noSerie, false)
            vista.mostrarError("Inicia sesión para guardar favoritos")
            return
        }
        val estabaEnFavoritos = sessionManager.esFavorito(noSerie)
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val res = modelo.toggleFavorito(cliente.id, noSerie)
                if (res.status && res.data != null) {
                    sessionManager.actualizarFavoritoLocal(noSerie, res.data.esFavorito, res.data.favoritosTotal)
                    vista.marcarFavorito(noSerie, res.data.esFavorito)
                    vista.mostrarError(res.message)
                } else {
                    vista.marcarFavorito(noSerie, estabaEnFavoritos)
                    vista.mostrarError(res.message.ifEmpty { "No se pudo actualizar favoritos" })
                }
            } catch (e: Exception) {
                vista.marcarFavorito(noSerie, estabaEnFavoritos)
                vista.mostrarError(ErrorParser.obtenerMensaje(e))
            }
        }
    }
}
