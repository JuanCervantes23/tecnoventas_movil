package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PedidoLineaResponse(
    @SerialName("serie") val serie: String = "",
    @SerialName("nombre") val nombre: String = "",
    @SerialName("cantidad") val cantidad: Int = 1,
    @SerialName("precio_venta") val precioVenta: Double = 0.0,
    @SerialName("subtotal") val subtotal: Double = 0.0
)
