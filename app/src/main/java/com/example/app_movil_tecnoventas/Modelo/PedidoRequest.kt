package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PedidoRequest(
    @SerialName("id_cliente") val idCliente: Int = 0,
    @SerialName("id_metodo_pago") val idMetodoPago: Int = 1,
    @SerialName("direccion_envio") val direccionEnvio: String = "",
    @SerialName("items") val items: List<PedidoItemRequest> = emptyList()
)
