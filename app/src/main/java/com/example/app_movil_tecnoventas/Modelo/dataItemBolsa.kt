package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataItemBolsa(
    @SerialName("no_serie") val noSerie: String = "",
    @SerialName("nombre") val nombre: String = "",
    @SerialName("marca") val marca: String = "",
    @SerialName("precio") val precio: Double = 0.0,
    @SerialName("imagen") val imagen: String = "",
    @SerialName("stock") val stock: Int = 1,
    @SerialName("cantidad") var cantidad: Int = 1
) {
    fun subtotal(): Double = precio * cantidad
}
