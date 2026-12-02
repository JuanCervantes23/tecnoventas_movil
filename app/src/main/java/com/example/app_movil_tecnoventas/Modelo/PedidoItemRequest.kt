package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PedidoItemRequest(
    @SerialName("vchNo_Serie") val noSerie: String = "",
    @SerialName("cantidad") val cantidad: Int = 1
)
