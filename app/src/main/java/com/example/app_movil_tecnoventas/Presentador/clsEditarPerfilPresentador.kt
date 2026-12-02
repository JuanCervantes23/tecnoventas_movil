package com.example.app_movil_tecnoventas.Presentador

import com.example.app_movil_tecnoventas.Modelo.ErrorParser
import com.example.app_movil_tecnoventas.Modelo.PerfilUpdateRequest
import com.example.app_movil_tecnoventas.Modelo.SessionManager
import com.example.app_movil_tecnoventas.Modelo.clsPerfilModelo
import com.example.app_movil_tecnoventas.Vista.EditarPerfilActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class clsEditarPerfilPresentador(private val vista: EditarPerfilActivity) {
    private val modelo = clsPerfilModelo()
    private val sessionManager = SessionManager(vista)

    fun cargarDatos() {
        val cliente = sessionManager.obtenerCliente()
        if (cliente == null) {
            vista.mostrarError("Debes iniciar sesión")
            vista.cerrarPantalla()
            return
        }
        vista.mostrarDatos(cliente)
    }

    fun guardar(
        nombre: String,
        apPaterno: String,
        apMaterno: String,
        telefono: String,
        calle: String,
        numExterior: String,
        colonia: String,
        codigoPostal: String,
        ciudad: String,
        estadoRep: String,
        referencias: String
    ) {
        val cliente = sessionManager.obtenerCliente() ?: return

        if (nombre.isEmpty() || apPaterno.isEmpty()) {
            vista.mostrarError("El nombre y apellido paterno son obligatorios")
            return
        }
        if (telefono.isNotEmpty() && !Regex("^[0-9]{10}$").matches(telefono)) {
            vista.mostrarError("El teléfono debe tener 10 dígitos numéricos")
            return
        }

        val req = PerfilUpdateRequest(
            idCliente = cliente.id,
            nombre = nombre,
            apellidoPaterno = apPaterno,
            apellidoMaterno = apMaterno,
            telefono = telefono,
            calle = calle,
            numExterior = numExterior,
            numInterior = cliente.numInterior,
            colonia = colonia,
            codigoPostal = codigoPostal,
            ciudad = ciudad,
            estadoRep = estadoRep,
            referencias = referencias
        )

        vista.mostrarCargando(true)
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val res = modelo.actualizarPerfil(req)
                if (res.status && res.data != null) {
                    val actualizado = cliente.copy(
                        nombre = req.nombre,
                        apellidoPaterno = req.apellidoPaterno,
                        apellidoMaterno = req.apellidoMaterno,
                        telefono = req.telefono,
                        calle = req.calle,
                        numExterior = req.numExterior,
                        colonia = req.colonia,
                        codigoPostal = req.codigoPostal,
                        ciudad = req.ciudad,
                        estadoRep = req.estadoRep,
                        referencias = req.referencias,
                        direccionCompleta = res.data.direccionCompleta
                    )
                    sessionManager.guardarCliente(actualizado)
                    vista.guardadoExitoso(res.message)
                } else {
                    vista.mostrarError(res.message.ifEmpty { "No se pudieron guardar los cambios" })
                }
            } catch (e: Exception) {
                vista.mostrarError(ErrorParser.obtenerMensaje(e))
            } finally {
                vista.mostrarCargando(false)
            }
        }
    }
}
