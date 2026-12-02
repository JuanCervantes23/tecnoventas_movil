package com.example.app_movil_tecnoventas.Vista

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.bitmap.FitCenter
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.example.app_movil_tecnoventas.Modelo.RetrofitCliente
import com.example.app_movil_tecnoventas.Modelo.dataDetalleProducto
import com.example.app_movil_tecnoventas.Presentador.clsDetalleProductoPresentador
import com.example.app_movil_tecnoventas.R
import java.text.NumberFormat
import java.util.Locale

class DetalleProductoActivity : AppCompatActivity() {
    private lateinit var presenter: clsDetalleProductoPresentador
    private lateinit var btnAtras: ImageButton
    private lateinit var btnFavorito: ImageButton
    private lateinit var imgProducto: ImageView
    private lateinit var txtMarcaCat: TextView
    private lateinit var txtNombre: TextView
    private lateinit var txtPrecio: TextView
    private lateinit var txtDisponibilidad: TextView
    private lateinit var txtDescripcion: TextView
    private lateinit var txtStockChip: TextView
    private lateinit var btnMenos: TextView
    private lateinit var txtCantidad: TextView
    private lateinit var btnMas: TextView
    private lateinit var btnAgregarBolsa: Button
    private lateinit var pbDetalle: ProgressBar

    private var cantidadSeleccionada = 1
    private var stockMaximo = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_producto)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        btnAtras = findViewById(R.id.btnAtrasDetalle)
        btnFavorito = findViewById(R.id.btnFavoritoDetalle)
        imgProducto = findViewById(R.id.imgProductoDetalle)
        txtMarcaCat = findViewById(R.id.txtMarcaCategoriaDetalle)
        txtNombre = findViewById(R.id.txtNombreDetalle)
        txtPrecio = findViewById(R.id.txtPrecioDetalle)
        txtDisponibilidad = findViewById(R.id.txtDisponibilidadDetalle)
        txtDescripcion = findViewById(R.id.txtDescripcionDetalle)
        txtStockChip = findViewById(R.id.txtStockChipDetalle)
        btnMenos = findViewById(R.id.btnMenosDetalle)
        txtCantidad = findViewById(R.id.txtCantidadDetalle)
        btnMas = findViewById(R.id.btnMasDetalle)
        btnAgregarBolsa = findViewById(R.id.btnAgregarBolsaDetalle)
        pbDetalle = findViewById(R.id.pbDetalle)

        val noSerie = intent.getStringExtra("no_serie") ?: ""
        presenter = clsDetalleProductoPresentador(this)
        if (noSerie.isNotEmpty()) {
            presenter.cargarDetalle(noSerie)
        }

        btnAtras.setOnClickListener { finish() }
        btnFavorito.setOnClickListener { presenter.alternarFavorito() }

        btnMenos.setOnClickListener {
            if (cantidadSeleccionada > 1) {
                cantidadSeleccionada--
                txtCantidad.text = cantidadSeleccionada.toString()
            }
        }
        btnMas.setOnClickListener {
            if (cantidadSeleccionada < stockMaximo) {
                cantidadSeleccionada++
                txtCantidad.text = cantidadSeleccionada.toString()
            }
        }
        btnAgregarBolsa.setOnClickListener {
            presenter.agregarABolsa(cantidadSeleccionada)
        }
    }

    fun mostrarCargando(cargando: Boolean) {
        pbDetalle.visibility = if (cargando) View.VISIBLE else View.GONE
    }

    fun mostrarDetalle(prod: dataDetalleProducto) {
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "MX"))
        stockMaximo = prod.stock
        txtMarcaCat.text = "${prod.marca} • ${prod.categoria}"
        txtNombre.text = prod.nombre
        val precioMostrar = if (prod.precioFinal > 0) prod.precioFinal else prod.precio
        txtPrecio.text = "${formato.format(precioMostrar)} MXN"
        txtDescripcion.text = prod.descripcion
        txtStockChip.text = "${prod.stock} en stock"

        cantidadSeleccionada = 1
        txtCantidad.text = "1"
        if (prod.stock > 0) {
            txtDisponibilidad.text = "✓ Disponible • Envío gratis"
            btnAgregarBolsa.isEnabled = true
        } else {
            txtDisponibilidad.text = "Agotado temporalmente"
            btnAgregarBolsa.isEnabled = false
        }

        val url = RetrofitCliente.urlImagen(prod.imagen.ifEmpty { prod.imagenPrincipal })
        Glide.with(this)
            .load(url)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .transform(FitCenter(), RoundedCorners(24))
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(imgProducto)
    }

    fun actualizarEstadoFavorito(esFavorito: Boolean, mensaje: String) {
        pintarFavorito(esFavorito)
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    // Amarillo dorado (#FFC107) si está en favoritos, gris (#9E9E9E) si no
    fun pintarFavorito(esFavorito: Boolean) {
        btnFavorito.setColorFilter(
            getColor(if (esFavorito) R.color.tv_estrella_activa else R.color.tv_estrella_inactiva)
        )
        btnFavorito.contentDescription = if (esFavorito) "Quitar de favoritos" else "Agregar a favoritos"
    }

    fun productoAgregadoExitoso(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }
}
