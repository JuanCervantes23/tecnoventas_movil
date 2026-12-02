package com.example.app_movil_tecnoventas.Modelo

import com.example.app_movil_tecnoventas.InterfaceApi.ApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object RetrofitCliente {
    const val BASE_URL = "https://equipo4.grupoc.io/api/"
    const val URL_RECUPERAR_PASSWORD = "https://equipo4.grupoc.io/recuperar_password.php"

    private val jsonConfig = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
        isLenient = true
        // Necesario para que viajen los valores por defecto en el cuerpo JSON
        // (ej. "accion":"toggle_favorito" que espera cliente_perfil.php)
        encodeDefaults = true
    }

    val apiService: ApiService by lazy {
        val contentType = "application/json".toMediaType()
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(jsonConfig.asConverterFactory(contentType = contentType))
            .build()
            .create(ApiService::class.java)
    }

    // vchImagen puede ser una URL completa (Cloudinary) o una ruta relativa
    // como "../uploads/productos/x.jpeg" guardada desde el panel web.
    fun urlImagen(ruta: String): String {
        val limpia = ruta.trim()
        if (limpia.isEmpty()) return ""
        if (limpia.startsWith("http://") || limpia.startsWith("https://")) return limpia
        val raizSitio = BASE_URL.removeSuffix("api/")
        return raizSitio + limpia.removePrefix("../").removePrefix("./").removePrefix("/")
    }
}
