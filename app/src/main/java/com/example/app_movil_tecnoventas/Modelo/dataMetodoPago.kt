package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataMetodoPago(
    @SerialName("id_MetodoPago") val idMetodoPago: Int = 0,
    @SerialName("vchNombre") val nombre: String = "",
    @SerialName("vchDescripcion") val descripcion: String = ""
)
