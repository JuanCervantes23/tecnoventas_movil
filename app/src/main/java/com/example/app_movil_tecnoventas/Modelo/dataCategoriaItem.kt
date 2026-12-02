package com.example.app_movil_tecnoventas.Modelo

data class dataCategoriaItem(
    val id: Int,
    val nombre: String,
    val subtitulo: String = ""
) {
    override fun toString(): String = nombre
}
