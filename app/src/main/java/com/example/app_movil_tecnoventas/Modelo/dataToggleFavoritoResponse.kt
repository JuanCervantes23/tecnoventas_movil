package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataToggleFavoritoResponse(
    @SerialName("es_favorito") val esFavorito: Boolean = false,
    @SerialName("favoritos_total") val favoritosTotal: Int = 0
)
