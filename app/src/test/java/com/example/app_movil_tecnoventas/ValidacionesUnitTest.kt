package com.example.app_movil_tecnoventas

import com.example.app_movil_tecnoventas.utils.FormatUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas unitarias de la lógica de validación usada por los Presentadores (Avance 3.2).
 * Se ejecutan en la JVM: clic derecho sobre este archivo -> Run 'ValidacionesUnitTest'.
 */
class ValidacionesUnitTest {

    @Test
    fun correo_formatoValidoEInvalido() {
        assertTrue(FormatUtils.correoValido("juan.otero@uthh.edu.mx"))
        assertTrue(FormatUtils.correoValido("  cliente@tecnoventas.com  "))
        assertFalse(FormatUtils.correoValido("juan.uthh.edu.mx"))
        assertFalse(FormatUtils.correoValido("juan@uthh"))
        assertFalse(FormatUtils.correoValido(""))
    }

    @Test
    fun password_longitudMinimaDeSeisCaracteres() {
        assertFalse(FormatUtils.passwordValida(""))
        assertFalse(FormatUtils.passwordValida("12345"))
        assertTrue(FormatUtils.passwordValida("123456"))
        assertTrue(FormatUtils.passwordValida("Tecno2026!"))
    }

    @Test
    fun precio_calculoConDescuento() {
        assertEquals(800.0, FormatUtils.precioConDescuento(1000.0, 20), 0.001)
        // AirPods Pro 2: $8,556.00 con 14% de descuento
        assertEquals(7358.16, FormatUtils.precioConDescuento(8556.0, 14), 0.001)
        assertEquals(1200.0, FormatUtils.precioConDescuento(1200.0, 0), 0.001)
        // Descuentos fuera de rango se limitan a 0..100
        assertEquals(0.0, FormatUtils.precioConDescuento(500.0, 150), 0.001)
        assertEquals(500.0, FormatUtils.precioConDescuento(500.0, -10), 0.001)
    }

    @Test
    fun stock_validacionDeDisponibilidad() {
        assertTrue(FormatUtils.hayStockDisponible(stock = 7, cantidadSolicitada = 1))
        assertTrue(FormatUtils.hayStockDisponible(stock = 7, cantidadSolicitada = 7))
        assertFalse(FormatUtils.hayStockDisponible(stock = 7, cantidadSolicitada = 8))
        assertFalse(FormatUtils.hayStockDisponible(stock = 0, cantidadSolicitada = 1))
        assertFalse(FormatUtils.hayStockDisponible(stock = 5, cantidadSolicitada = 0))
    }
}
