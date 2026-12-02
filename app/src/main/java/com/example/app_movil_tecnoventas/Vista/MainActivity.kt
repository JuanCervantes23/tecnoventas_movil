package com.example.app_movil_tecnoventas.Vista

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.app_movil_tecnoventas.Adaptador.ProductoHorizontalAdaptador
import com.example.app_movil_tecnoventas.Modelo.SessionManager
import com.example.app_movil_tecnoventas.Modelo.dataProducto
import com.example.app_movil_tecnoventas.Presentador.clsInicioPresentador
import com.example.app_movil_tecnoventas.R

class MainActivity : AppCompatActivity() {
    private lateinit var presenter: clsInicioPresentador
    private lateinit var txtSaludo: TextView
    private lateinit var btnNotificaciones: ImageButton
    private lateinit var btnExplorarBanner: Button
    private lateinit var btnVerTodo: TextView
    private lateinit var rvLanzamientos: RecyclerView
    private lateinit var pbInicio: ProgressBar
    private lateinit var adaptador: ProductoHorizontalAdaptador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        txtSaludo = findViewById(R.id.txtSaludoUsuario)
        btnNotificaciones = findViewById(R.id.btnNotificacionesInicio)
        btnExplorarBanner = findViewById(R.id.btnExplorarBanner)
        btnVerTodo = findViewById(R.id.txtVerTodoLanzamientos)
        rvLanzamientos = findViewById(R.id.rvLanzamientosInicio)
        pbInicio = findViewById(R.id.pbInicio)

        val cliente = SessionManager(this).obtenerCliente()
        txtSaludo.text = "Hola, ${cliente?.nombre ?: "Cliente"}"

        adaptador = ProductoHorizontalAdaptador(
            lista = emptyList(),
            alClicProducto = { prod -> abrirDetalle(prod.noSerie) },
            alClicFavorito = { prod -> presenter.alternarFavorito(prod.noSerie) }
        )
        rvLanzamientos.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvLanzamientos.adapter = adaptador

        btnNotificaciones.setOnClickListener {
            startActivity(Intent(this, MisPedidosActivity::class.java))
        }
        btnExplorarBanner.setOnClickListener {
            startActivity(Intent(this, ComprarActivity::class.java))
        }
        btnVerTodo.setOnClickListener {
            startActivity(Intent(this, ComprarActivity::class.java))
        }

        presenter = clsInicioPresentador(this)
        presenter.cargarInicio()
    }

    override fun onResume() {
        super.onResume()
        BottomNavHelper.configurar(this, BottomNavHelper.Tab.INICIO)
        // Refresca las estrellas al volver del detalle o de Favoritos
        presenter.cargarFavoritos()
    }

    fun mostrarCargando(cargando: Boolean) {
        pbInicio.visibility = if (cargando) View.VISIBLE else View.GONE
    }

    fun mostrarProductosInicio(productos: List<dataProducto>) {
        adaptador.actualizarLista(productos.take(10))
    }

    fun mostrarFavoritos(series: Set<String>) {
        adaptador.actualizarFavoritos(series)
    }

    fun marcarFavorito(noSerie: String, esFavorito: Boolean) {
        adaptador.marcarFavorito(noSerie, esFavorito)
    }

    private fun abrirDetalle(noSerie: String) {
        val intent = Intent(this, DetalleProductoActivity::class.java)
        intent.putExtra("no_serie", noSerie)
        startActivity(intent)
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}
