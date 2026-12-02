package com.example.app_movil_tecnoventas.Vista

import android.content.Intent
import android.os.Bundle
import android.view.View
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
import com.example.app_movil_tecnoventas.Adaptador.FavoritoAdaptador
import com.example.app_movil_tecnoventas.Modelo.dataFavoritoProducto
import com.example.app_movil_tecnoventas.Presentador.clsFavoritosPresentador
import com.example.app_movil_tecnoventas.R

class FavoritosActivity : AppCompatActivity() {
    private lateinit var presenter: clsFavoritosPresentador
    private lateinit var btnAtras: ImageButton
    private lateinit var txtContador: TextView
    private lateinit var txtSinFavoritos: TextView
    private lateinit var rvFavoritos: RecyclerView
    private lateinit var pbFavoritos: ProgressBar
    private lateinit var adaptador: FavoritoAdaptador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_favoritos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        btnAtras = findViewById(R.id.btnAtrasFavoritos)
        txtContador = findViewById(R.id.txtContadorFavoritos)
        txtSinFavoritos = findViewById(R.id.txtSinFavoritos)
        rvFavoritos = findViewById(R.id.rvFavoritos)
        pbFavoritos = findViewById(R.id.pbFavoritos)

        presenter = clsFavoritosPresentador(this)

        adaptador = FavoritoAdaptador(
            lista = emptyList(),
            alClicProducto = { prod ->
                val intent = Intent(this, DetalleProductoActivity::class.java)
                intent.putExtra("no_serie", prod.noSerie)
                startActivity(intent)
            },
            alClicQuitar = { prod -> presenter.quitarFavorito(prod) }
        )
        rvFavoritos.layoutManager = LinearLayoutManager(this)
        rvFavoritos.adapter = adaptador

        btnAtras.setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        // Se recarga al volver del detalle por si cambió algún favorito
        presenter.cargarFavoritos()
    }

    fun mostrarCargando(cargando: Boolean) {
        pbFavoritos.visibility = if (cargando) View.VISIBLE else View.GONE
    }

    fun mostrarFavoritos(lista: List<dataFavoritoProducto>) {
        adaptador.actualizarLista(lista)
        actualizarEstadoVacio(lista.size)
    }

    fun eliminarFavorito(noSerie: String, totalRestante: Int) {
        adaptador.eliminarProducto(noSerie)
        actualizarEstadoVacio(totalRestante)
    }

    fun restaurarFavorito(noSerie: String) {
        adaptador.restaurarProducto(noSerie)
    }

    private fun actualizarEstadoVacio(total: Int) {
        txtContador.text = if (total == 1) "1 producto" else "$total productos"
        txtSinFavoritos.visibility = if (total == 0) View.VISIBLE else View.GONE
        rvFavoritos.visibility = if (total == 0) View.GONE else View.VISIBLE
    }

    fun mostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}
