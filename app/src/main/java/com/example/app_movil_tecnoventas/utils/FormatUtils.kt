package com.example.app_movil_tecnoventas.utils

import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToLong

/**
 * Funciones auxiliares de formateo y validación (Kotlin puro, sin dependencias de Android)
 * para que puedan probarse con pruebas unitarias JUnit en la JVM.
 */
object FormatUtils {

    private val LOCALE_MX: Locale = Locale.forLanguageTag("es-MX")
    private val REGEX_CORREO = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val REGEX_TELEFONO = Regex("^[0-9]{10}$")
    const val LONGITUD_MINIMA_PASSWORD = 6

    // ===================== Formateo =====================

    /** Formatea un monto como moneda mexicana, ej. 8556.0 -> "$8,556.00 MXN". */
    fun formatoMXN(monto: Double, conSufijo: Boolean = true): String {
        val formato = NumberFormat.getCurrencyInstance(LOCALE_MX)
        val texto = formato.format(monto)
        return if (conSufijo) "$texto MXN" else texto
    }

    /** Redondea a 2 decimales (centavos). */
    fun redondearCentavos(valor: Double): Double = (valor * 100.0).roundToLong() / 100.0

    /** Calcula el precio final aplicando un porcentaje de descuento (0 a 100). */
    fun precioConDescuento(precio: Double, porcentajeDescuento: Int): Double {
        if (precio <= 0.0) return 0.0
        val descuento = porcentajeDescuento.coerceIn(0, 100)
        return redondearCentavos(precio * (100 - descuento) / 100.0)
    }

    // ===================== Validaciones de texto =====================

    fun textoNoVacio(vararg campos: String): Boolean = campos.all { it.isNotBlank() }

    fun correoValido(correo: String): Boolean = REGEX_CORREO.matches(correo.trim())

    fun passwordValida(password: String): Boolean = password.length >= LONGITUD_MINIMA_PASSWORD

    /** El teléfono es opcional: vacío es válido; si se captura debe tener 10 dígitos. */
    fun telefonoValido(telefono: String): Boolean =
        telefono.isEmpty() || REGEX_TELEFONO.matches(telefono)

    // ===================== Validaciones de URL =====================

    fun urlValida(url: String): Boolean {
        val limpia = url.trim()
        return (limpia.startsWith("https://") || limpia.startsWith("http://")) &&
                limpia.substringAfter("://").contains(".")
    }

    fun esUrlSegura(url: String): Boolean = url.trim().startsWith("https://")

    // ===================== Inventario =====================

    /** Indica si se puede surtir la cantidad solicitada con el stock disponible. */
    fun hayStockDisponible(stock: Int, cantidadSolicitada: Int = 1): Boolean =
        cantidadSolicitada > 0 && stock > 0 && cantidadSolicitada <= stock
}
