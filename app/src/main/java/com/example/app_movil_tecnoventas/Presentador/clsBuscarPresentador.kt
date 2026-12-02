package com.example.app_movil_tecnoventas.Presentador

import com.example.app_movil_tecnoventas.Modelo.ErrorParser
import com.example.app_movil_tecnoventas.Modelo.clsTiendaModelo
import com.example.app_movil_tecnoventas.Vista.BuscarActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class clsBuscarPresentador(private val vista: BuscarActivity) {
    private val modelo = clsTiendaModelo()

    fun buscar(termino: String) {
        vista.mostrarCargando(true)
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val resultados = modelo.listarProductos(buscar = termino)
                vista.mostrarResultados(termino, resultados)
            } catch (e: Exception) {
                vista.mostrarError(ErrorParser.obtenerMensaje(e))
            } finally {
                vista.mostrarCargando(false)
            }
        }
    }
}
