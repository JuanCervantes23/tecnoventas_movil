package com.example.app_movil_tecnoventas.Presentador

import com.example.app_movil_tecnoventas.Modelo.ErrorParser
import com.example.app_movil_tecnoventas.Modelo.SessionManager
import com.example.app_movil_tecnoventas.Modelo.clsTiendaModelo
import com.example.app_movil_tecnoventas.Modelo.dataFavoritoProducto
import com.example.app_movil_tecnoventas.Vista.FavoritosActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class clsFavoritosPresentador(private val vista: FavoritosActivity) {
    private val modelo = clsTiendaModelo()
    private val sessionManager = SessionManager(vista)
    private var listaFavoritos: List<dataFavoritoProducto> = emptyList()

    fun cargarFavoritos() {
        val cliente = sessionManager.obtenerCliente()
        if (cliente == null) {
            vista.mostrarError("Inicia sesión para ver tus favoritos")
            vista.mostrarFavoritos(emptyList())
            return
        }
        vista.mostrarCargando(true)
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val favoritos = modelo.obtenerFavoritos(cliente.id)
                if (favoritos != null) {
                    listaFavoritos = favoritos
                    sessionManager.guardarSeriesFavoritas(favoritos.map { it.noSerie }.toSet())
                    vista.mostrarFavoritos(favoritos)
                } else {
                    vista.mostrarError("No se pudieron obtener tus favoritos")
                    vista.mostrarFavoritos(emptyList())
                }
            } catch (e: Exception) {
                vista.mostrarError(ErrorParser.obtenerMensaje(e))
            } finally {
                vista.mostrarCargando(false)
            }
        }
    }

    fun quitarFavorito(producto: dataFavoritoProducto) {
        val cliente = sessionManager.obtenerCliente() ?: return
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val res = modelo.toggleFavorito(cliente.id, producto.noSerie)
                if (res.status && res.data != null) {
                    sessionManager.actualizarFavoritoLocal(producto.noSerie, res.data.esFavorito, res.data.favoritosTotal)
                    if (!res.data.esFavorito) {
                        listaFavoritos = listaFavoritos.filter { it.noSerie != producto.noSerie }
                        vista.eliminarFavorito(producto.noSerie, listaFavoritos.size)
                        vista.mostrarMensaje(res.message)
                    } else {
                        // Ya se había quitado desde otra pantalla: se recarga la lista real
                        cargarFavoritos()
                    }
                } else {
                    vista.restaurarFavorito(producto.noSerie)
                    vista.mostrarError(res.message.ifEmpty { "No se pudo quitar de favoritos" })
                }
            } catch (e: Exception) {
                vista.restaurarFavorito(producto.noSerie)
                vista.mostrarError(ErrorParser.obtenerMensaje(e))
            }
        }
    }
}
