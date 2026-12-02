package com.example.app_movil_tecnoventas.Vista

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.PopupMenu
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.app_movil_tecnoventas.Adaptador.ProductoGridAdaptador
import com.example.app_movil_tecnoventas.Modelo.dataProducto
import com.example.app_movil_tecnoventas.Presentador.clsComprarPresentador
import com.example.app_movil_tecnoventas.R

class ComprarActivity : AppCompatActivity() {
    private lateinit var presenter: clsComprarPresentador
    private lateinit var btnFiltroCategoria: TextView
    private lateinit var txtContador: TextView
    private lateinit var btnBuscarTop: ImageButton
    private lateinit var chipTodos: TextView
    private lateinit var chipOrdenar: TextView
    private lateinit var rvProductos: RecyclerView
    private lateinit var pbComprar: ProgressBar
    private lateinit var adaptador: ProductoGridAdaptador

    private var categoriasDisponibles: List<String> = emptyList()
    private var marcasDisponibles: List<String> = emptyList()
    private var ordenAscendente = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_comprar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        btnFiltroCategoria = findViewById(R.id.btnSelectorCategoria)
        txtContador = findViewById(R.id.txtContadorProductos)
        btnBuscarTop = findViewById(R.id.btnBuscarComprar)
        chipTodos = findViewById(R.id.chipTodosComprar)
        chipOrdenar = findViewById(R.id.chipOrdenarComprar)
        rvProductos = findViewById(R.id.rvProductosComprar)
        pbComprar = findViewById(R.id.pbComprar)

        adaptador = ProductoGridAdaptador(
            lista = emptyList(),
            alClicProducto = { prod ->
                val intent = Intent(this, DetalleProductoActivity::class.java)
                intent.putExtra("no_serie", prod.noSerie)
                startActivity(intent)
            },
            alClicFavorito = { prod ->
                presenter.alternarFavorito(prod.noSerie)
            }
        )
        rvProductos.layoutManager = GridLayoutManager(this, 2)
        rvProductos.adapter = adaptador

        presenter = clsComprarPresentador(this)
        presenter.cargarCatalogo()

        btnFiltroCategoria.setOnClickListener { mostrarMenuCategorias(it) }
        btnBuscarTop.setOnClickListener {
            startActivity(Intent(this, BuscarActivity::class.java))
        }
        chipTodos.setOnClickListener {
            btnFiltroCategoria.text = "Todo ▾"
            presenter.cargarCatalogo()
        }
        chipOrdenar.setOnClickListener {
            ordenAscendente = !ordenAscendente
            chipOrdenar.text = if (ordenAscendente) "↑↓ Precio: Menor" else "↑↓ Precio: Mayor"
            presenter.ordenarProductos(ordenAscendente)
        }
    }

    override fun onResume() {
        super.onResume()
        BottomNavHelper.configurar(this, BottomNavHelper.Tab.COMPRAR)
        // Refresca las estrellas al volver del detalle o de Favoritos
        presenter.cargarFavoritos()
    }

    private fun mostrarMenuCategorias(anchor: View) {
        val popup = PopupMenu(this, anchor)
        popup.menu.add(0, 0, 0, "Todo")
        categoriasDisponibles.forEachIndexed { idx, cat ->
            popup.menu.add(1, idx + 1, idx + 1, cat)
        }
        marcasDisponibles.take(5).forEachIndexed { idx, marca ->
            popup.menu.add(2, 100 + idx, 100 + idx, "Marca: $marca")
        }

        popup.setOnMenuItemClickListener { item ->
            val titulo = item.title.toString()
            when {
                item.itemId == 0 -> {
                    btnFiltroCategoria.text = "Todo ▾"
                    presenter.cargarCatalogo()
                }
                titulo.startsWith("Marca: ") -> {
                    val marca = titulo.removePrefix("Marca: ")
                    btnFiltroCategoria.text = "$marca ▾"
                    presenter.cargarCatalogo(marcaFiltro = marca)
                }
                else -> {
                    btnFiltroCategoria.text = "$titulo ▾"
                    presenter.cargarCatalogo(categoriaFiltro = titulo)
                }
            }
            true
        }
        popup.show()
    }

    fun actualizarFiltrosDisponibles(categorias: List<String>, marcas: List<String>) {
        if (categoriasDisponibles.isEmpty()) categoriasDisponibles = categorias
        if (marcasDisponibles.isEmpty()) marcasDisponibles = marcas
    }

    fun mostrarCargando(cargando: Boolean) {
        pbComprar.visibility = if (cargando) View.VISIBLE else View.GONE
    }

    fun mostrarCatalogo(lista: List<dataProducto>) {
        txtContador.text = "${lista.size} productos disponibles"
        adaptador.actualizarLista(lista)
    }

    fun mostrarFavoritos(series: Set<String>) {
        adaptador.actualizarFavoritos(series)
    }

    fun marcarFavorito(noSerie: String, esFavorito: Boolean) {
        adaptador.marcarFavorito(noSerie, esFavorito)
    }

    fun mostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}
