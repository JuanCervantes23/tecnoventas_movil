package com.example.app_movil_tecnoventas.Vista

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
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
import com.example.app_movil_tecnoventas.Adaptador.ProductoBusquedaAdaptador
import com.example.app_movil_tecnoventas.Modelo.dataProducto
import com.example.app_movil_tecnoventas.Presentador.clsBuscarPresentador
import com.example.app_movil_tecnoventas.R

class BuscarActivity : AppCompatActivity() {
    private lateinit var presenter: clsBuscarPresentador
    private lateinit var etBuscar: EditText
    private lateinit var btnLimpiar: ImageButton
    private lateinit var chipPop1: TextView
    private lateinit var chipPop2: TextView
    private lateinit var chipPop3: TextView
    private lateinit var txtTituloResultados: TextView
    private lateinit var txtContadorResultados: TextView
    private lateinit var rvResultados: RecyclerView
    private lateinit var pbBuscar: ProgressBar
    private lateinit var adaptador: ProductoBusquedaAdaptador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_buscar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        etBuscar = findViewById(R.id.etBuscarProducto)
        btnLimpiar = findViewById(R.id.btnLimpiarBusqueda)
        chipPop1 = findViewById(R.id.chipPopular1)
        chipPop2 = findViewById(R.id.chipPopular2)
        chipPop3 = findViewById(R.id.chipPopular3)
        txtTituloResultados = findViewById(R.id.txtTituloResultadosBusqueda)
        txtContadorResultados = findViewById(R.id.txtContadorResultadosBusqueda)
        rvResultados = findViewById(R.id.rvResultadosBusqueda)
        pbBuscar = findViewById(R.id.pbBuscar)

        adaptador = ProductoBusquedaAdaptador(emptyList()) { prod ->
            val intent = Intent(this, DetalleProductoActivity::class.java)
            intent.putExtra("no_serie", prod.noSerie)
            startActivity(intent)
        }
        rvResultados.layoutManager = LinearLayoutManager(this)
        rvResultados.adapter = adaptador

        presenter = clsBuscarPresentador(this)
        presenter.buscar("")

        etBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val q = s?.toString()?.trim() ?: ""
                btnLimpiar.visibility = if (q.isNotEmpty()) View.VISIBLE else View.GONE
                presenter.buscar(q)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnLimpiar.setOnClickListener { etBuscar.setText("") }
        chipPop1.setOnClickListener { etBuscar.setText("iPhone") }
        chipPop2.setOnClickListener { etBuscar.setText("Laptop") }
        chipPop3.setOnClickListener { etBuscar.setText("Logitech") }
    }

    override fun onResume() {
        super.onResume()
        BottomNavHelper.configurar(this, BottomNavHelper.Tab.BUSCAR)
    }

    fun mostrarCargando(cargando: Boolean) {
        pbBuscar.visibility = if (cargando) View.VISIBLE else View.GONE
    }

    fun mostrarResultados(termino: String, lista: List<dataProducto>) {
        txtTituloResultados.text = if (termino.isEmpty()) "Todos los productos" else "Resultados para \"$termino\""
        txtContadorResultados.text = "${lista.size} encontrados"
        adaptador.actualizarLista(lista)
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}
