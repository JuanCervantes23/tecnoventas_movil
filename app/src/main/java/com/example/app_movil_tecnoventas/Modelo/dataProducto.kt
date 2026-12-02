package com.example.app_movil_tecnoventas.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataProducto(
    @SerialName("no_serie") val noSerie: String = "",
    @SerialName("nombre") val nombre: String = "",
    @SerialName("descripcion") val descripcion: String = "",
    @SerialName("marca") val marca: String = "",
    @SerialName("id_marca") val idMarca: Int = 0,
    @SerialName("categoria") val categoria: String = "",
    @SerialName("id_categoria") val idCategoria: Int = 0,
    @SerialName("precio") val precio: Double = 0.0,
    @SerialName("stock") val stock: Int = 0,
    @SerialName("imagen") val imagen: String = ""
)
