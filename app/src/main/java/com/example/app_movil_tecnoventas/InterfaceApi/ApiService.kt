package com.example.app_movil_tecnoventas.InterfaceApi

import com.example.app_movil_tecnoventas.Modelo.ApiResponse
import com.example.app_movil_tecnoventas.Modelo.LoginRequest
import com.example.app_movil_tecnoventas.Modelo.PedidoRequest
import com.example.app_movil_tecnoventas.Modelo.PedidoResponse
import com.example.app_movil_tecnoventas.Modelo.PerfilUpdateRequest
import com.example.app_movil_tecnoventas.Modelo.RegistroRequest
import com.example.app_movil_tecnoventas.Modelo.ToggleFavoritoRequest
import com.example.app_movil_tecnoventas.Modelo.dataCliente
import com.example.app_movil_tecnoventas.Modelo.dataDetalleProducto
import com.example.app_movil_tecnoventas.Modelo.dataMetodoPago
import com.example.app_movil_tecnoventas.Modelo.dataPedidosClienteResponse
import com.example.app_movil_tecnoventas.Modelo.dataPreguntaSeguridad
import com.example.app_movil_tecnoventas.Modelo.dataProducto
import com.example.app_movil_tecnoventas.Modelo.dataToggleFavoritoResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    // Catálogo, Inicio y Buscador (Juan Francisco)
    @GET("productos_listar.php")
    suspend fun listarProductos(
        @Query("categoria") categoria: String = "",
        @Query("buscar") buscar: String = ""
    ): ApiResponse<List<dataProducto>>

    // Detalle de producto (Juan Francisco)
    @GET("producto_detalle.php")
    suspend fun obtenerDetalleProducto(
        @Query("no_serie") noSerie: String
    ): ApiResponse<dataDetalleProducto>

    // Métodos de pago (Ángel David)
    @GET("metodos_pago_listar.php")
    suspend fun listarMetodosPago(): ApiResponse<List<dataMetodoPago>>

    // Crear pedido (Ángel David)
    @POST("pedido_crear.php")
    suspend fun crearPedido(
        @Body pedido: PedidoRequest
    ): ApiResponse<PedidoResponse>

    // Obtener perfil completo y favoritos (Tomasa)
    @GET("cliente_perfil.php")
    suspend fun obtenerPerfil(
        @Query("id_cliente") idCliente: Int
    ): ApiResponse<dataCliente>

    // Actualizar perfil y dirección de envío (Tomasa)
    @POST("cliente_perfil.php")
    suspend fun actualizarPerfil(
        @Body datos: PerfilUpdateRequest
    ): ApiResponse<dataCliente>

    // Alternar favorito corazón (Tomasa)
    @POST("cliente_perfil.php")
    suspend fun toggleFavorito(
        @Body datos: ToggleFavoritoRequest
    ): ApiResponse<dataToggleFavoritoResponse>

    // Historial de pedidos y pedido activo (Tomasa)
    @GET("cliente_pedidos.php")
    suspend fun obtenerPedidosCliente(
        @Query("id_cliente") idCliente: Int
    ): ApiResponse<dataPedidosClienteResponse>

    // Inicio de sesión (Oscar Abdiel)
    @POST("cliente_login.php")
    suspend fun loginCliente(
        @Body request: LoginRequest
    ): ApiResponse<dataCliente>

    // Preguntas de seguridad (Oscar Abdiel)
    @GET("cliente_registro.php")
    suspend fun obtenerPreguntasSeguridad(): ApiResponse<List<dataPreguntaSeguridad>>

    // Registro de cliente (Oscar Abdiel)
    @POST("cliente_registro.php")
    suspend fun registrarCliente(
        @Body request: RegistroRequest
    ): ApiResponse<dataCliente>
}
