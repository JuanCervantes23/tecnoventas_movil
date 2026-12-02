package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataDetallePedido(
    @SerialName("no_serie") val noSerie: String = "",
    @SerialName("nombre") val nombre: String = "",
    @SerialName("imagen") val imagen: String = "",
    @SerialName("cantidad") val cantidad: Int = 1,
    @SerialName("precio_unitario") val precioUnitario: Double = 0.0,
    @SerialName("subtotal") val subtotal: Double = 0.0
)
