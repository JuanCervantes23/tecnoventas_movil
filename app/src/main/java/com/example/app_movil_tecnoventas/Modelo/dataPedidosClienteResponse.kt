package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataPedidosClienteResponse(
    @SerialName("pedido_activo") val pedidoActivo: dataPedido? = null,
    @SerialName("historial") val historial: List<dataPedido> = emptyList()
)
