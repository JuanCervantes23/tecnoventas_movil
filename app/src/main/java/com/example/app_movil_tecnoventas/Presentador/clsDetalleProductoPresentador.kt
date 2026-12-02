package com.example.app_movil_tecnoventas.Presentador

import com.example.app_movil_tecnoventas.Modelo.BolsaManager
import com.example.app_movil_tecnoventas.Modelo.ErrorParser
import com.example.app_movil_tecnoventas.Modelo.SessionManager
import com.example.app_movil_tecnoventas.Modelo.clsTiendaModelo
import com.example.app_movil_tecnoventas.Modelo.dataDetalleProducto
import com.example.app_movil_tecnoventas.Modelo.dataItemBolsa
import com.example.app_movil_tecnoventas.Vista.DetalleProductoActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class clsDetalleProductoPresentador(private val vista: DetalleProductoActivity) {
    private val modelo = clsTiendaModelo()
    private val bolsaManager = BolsaManager(vista)
    private val sessionManager = SessionManager(vista)
    private var productoActual: dataDetalleProducto? = null

    fun cargarDetalle(noSerie: String) {
        vista.mostrarCargando(true)
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val detalle = modelo.obtenerDetalleProducto(noSerie)
                if (detalle != null) {
                    productoActual = detalle
                    vista.mostrarDetalle(detalle)
                    sincronizarFavorito(detalle.noSerie)
                } else {
                    vista.mostrarError("No se encontró el producto")
                }
            } catch (e: Exception) {
                vista.mostrarError(ErrorParser.obtenerMensaje(e))
            } finally {
                vista.mostrarCargando(false)
            }
        }
    }

    fun agregarABolsa(cantidad: Int) {
        val prod = productoActual ?: return
        if (prod.stock <= 0) {
            vista.mostrarError("Producto agotado")
            return
        }
        val item = dataItemBolsa(
            noSerie = prod.noSerie,
            nombre = prod.nombre,
            marca = prod.marca,
            precio = if (prod.precioFinal > 0) prod.precioFinal else prod.precio,
            imagen = prod.imagen.ifEmpty { prod.imagenPrincipal },
            stock = prod.stock,
            cantidad = cantidad
        )
        val agregado = bolsaManager.agregarProducto(item)
        if (agregado) {
            vista.productoAgregadoExitoso("Agregado a tu bolsa (${bolsaManager.totalArticulos()} artículos)")
        } else {
            vista.mostrarError("No puedes superar el stock disponible (${prod.stock})")
        }
    }

    fun alternarFavorito() {
        val prod = productoActual ?: return
        val cliente = sessionManager.obtenerCliente()
        if (cliente == null) {
            vista.mostrarError("Inicia sesión para guardar favoritos")
            return
        }
        // Cambio visual inmediato; se confirma o revierte con la respuesta de la API
        val estabaEnFavoritos = sessionManager.esFavorito(prod.noSerie)
        vista.pintarFavorito(!estabaEnFavoritos)
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val res = modelo.toggleFavorito(cliente.id, prod.noSerie)
                if (res.status && res.data != null) {
                    sessionManager.actualizarFavoritoLocal(prod.noSerie, res.data.esFavorito, res.data.favoritosTotal)
                    vista.actualizarEstadoFavorito(res.data.esFavorito, res.message)
                } else {
                    vista.pintarFavorito(estabaEnFavoritos)
                    vista.mostrarError(res.message.ifEmpty { "No se pudo actualizar favoritos" })
                }
            } catch (e: Exception) {
                vista.pintarFavorito(estabaEnFavoritos)
                vista.mostrarError(ErrorParser.obtenerMensaje(e))
            }
        }
    }

    // Al abrir el detalle: estrella según caché local y luego confirmada con la API
    private fun sincronizarFavorito(noSerie: String) {
        val cliente = sessionManager.obtenerCliente() ?: return
        vista.pintarFavorito(sessionManager.esFavorito(noSerie))
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val series = modelo.obtenerSeriesFavoritas(cliente.id)
                if (series != null) {
                    sessionManager.guardarSeriesFavoritas(series)
                    vista.pintarFavorito(series.contains(noSerie))
                }
            } catch (e: Exception) {
                // Se conserva el estado de la caché local
            }
        }
    }
}
