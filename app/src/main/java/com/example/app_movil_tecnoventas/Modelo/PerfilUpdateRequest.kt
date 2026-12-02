package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PerfilUpdateRequest(
    @SerialName("accion") val accion: String = "actualizar_perfil",
    @SerialName("id_cliente") val idCliente: Int = 0,
    @SerialName("nombre") val nombre: String = "",
    @SerialName("apellido_paterno") val apellidoPaterno: String = "",
    @SerialName("apellido_materno") val apellidoMaterno: String = "",
    @SerialName("telefono") val telefono: String = "",
    @SerialName("calle") val calle: String = "",
    @SerialName("num_exterior") val numExterior: String = "",
    @SerialName("num_interior") val numInterior: String = "",
    @SerialName("colonia") val colonia: String = "",
    @SerialName("codigo_postal") val codigoPostal: String = "",
    @SerialName("ciudad") val ciudad: String = "",
    @SerialName("estado_rep") val estadoRep: String = "",
    @SerialName("referencias") val referencias: String = ""
)
