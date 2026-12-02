package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ToggleFavoritoRequest(
    @SerialName("accion") val accion: String = "toggle_favorito",
    @SerialName("id_cliente") val idCliente: Int = 0,
    @SerialName("vchNo_Serie") val noSerie: String = ""
)
