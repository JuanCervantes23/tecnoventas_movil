package com.example.app_movil_tecnoventas.Modelo

class clsTiendaModelo {

    suspend fun listarProductos(categoria: String = "", buscar: String = ""): List<dataProducto> {
        val respuesta = RetrofitCliente.apiService.listarProductos(categoria, buscar)
        return if (respuesta.status && respuesta.data != null) {
            respuesta.data
        } else {
            emptyList()
        }
    }

    suspend fun obtenerDetalleProducto(noSerie: String): dataDetalleProducto? {
        val respuesta = RetrofitCliente.apiService.obtenerDetalleProducto(noSerie)
        return if (respuesta.status) respuesta.data else null
    }

    suspend fun toggleFavorito(idCliente: Int, noSerie: String): ApiResponse<dataToggleFavoritoResponse> {
        return RetrofitCliente.apiService.toggleFavorito(
            ToggleFavoritoRequest(idCliente = idCliente, noSerie = noSerie)
        )
    }

    // Favoritos reales del cliente (vienen en cliente_perfil.php -> "favoritos")
    suspend fun obtenerFavoritos(idCliente: Int): List<dataFavoritoProducto>? {
        val respuesta = RetrofitCliente.apiService.obtenerPerfil(idCliente)
        return if (respuesta.status && respuesta.data != null) respuesta.data.favoritos else null
    }

    suspend fun obtenerSeriesFavoritas(idCliente: Int): Set<String>? {
        return obtenerFavoritos(idCliente)?.map { it.noSerie }?.toSet()
    }
}
