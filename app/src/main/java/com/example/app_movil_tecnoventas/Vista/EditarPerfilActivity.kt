package com.example.app_movil_tecnoventas.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.app_movil_tecnoventas.Modelo.dataCliente
import com.example.app_movil_tecnoventas.Presentador.clsEditarPerfilPresentador
import com.example.app_movil_tecnoventas.R

class EditarPerfilActivity : AppCompatActivity() {
    private lateinit var presenter: clsEditarPerfilPresentador
    private lateinit var btnAtras: ImageButton
    private lateinit var etNombre: EditText
    private lateinit var etApPaterno: EditText
    private lateinit var etApMaterno: EditText
    private lateinit var etTelefono: EditText
    private lateinit var etCalle: EditText
    private lateinit var etNumExt: EditText
    private lateinit var etColonia: EditText
    private lateinit var etCP: EditText
    private lateinit var etCiudad: EditText
    private lateinit var etEstado: EditText
    private lateinit var etReferencias: EditText
    private lateinit var btnGuardar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_editar_perfil)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        btnAtras = findViewById(R.id.btnAtrasEditarPerfil)
        etNombre = findViewById(R.id.etNombreEdit)
        etApPaterno = findViewById(R.id.etApPaternoEdit)
        etApMaterno = findViewById(R.id.etApMaternoEdit)
        etTelefono = findViewById(R.id.etTelefonoEdit)
        etCalle = findViewById(R.id.etCalleEdit)
        etNumExt = findViewById(R.id.etNumExtEdit)
        etColonia = findViewById(R.id.etColoniaEdit)
        etCP = findViewById(R.id.etCPEdit)
        etCiudad = findViewById(R.id.etCiudadEdit)
        etEstado = findViewById(R.id.etEstadoEdit)
        etReferencias = findViewById(R.id.etReferenciasEdit)
        btnGuardar = findViewById(R.id.btnGuardarPerfil)

        presenter = clsEditarPerfilPresentador(this)
        presenter.cargarDatos()

        btnAtras.setOnClickListener { finish() }
        btnGuardar.setOnClickListener {
            presenter.guardar(
                nombre = etNombre.text.toString().trim(),
                apPaterno = etApPaterno.text.toString().trim(),
                apMaterno = etApMaterno.text.toString().trim(),
                telefono = etTelefono.text.toString().trim(),
                calle = etCalle.text.toString().trim(),
                numExterior = etNumExt.text.toString().trim(),
                colonia = etColonia.text.toString().trim(),
                codigoPostal = etCP.text.toString().trim(),
                ciudad = etCiudad.text.toString().trim(),
                estadoRep = etEstado.text.toString().trim(),
                referencias = etReferencias.text.toString().trim()
            )
        }
    }

    fun mostrarDatos(cliente: dataCliente) {
        etNombre.setText(cliente.nombre)
        etApPaterno.setText(cliente.apellidoPaterno)
        etApMaterno.setText(cliente.apellidoMaterno)
        etTelefono.setText(cliente.telefono)
        etCalle.setText(cliente.calle)
        etNumExt.setText(cliente.numExterior)
        etColonia.setText(cliente.colonia)
        etCP.setText(cliente.codigoPostal)
        etCiudad.setText(cliente.ciudad)
        etEstado.setText(cliente.estadoRep)
        etReferencias.setText(cliente.referencias)
    }

    fun mostrarCargando(cargando: Boolean) {
        btnGuardar.isEnabled = !cargando
        btnGuardar.text = if (cargando) "Guardando..." else "Guardar cambios"
    }

    fun guardadoExitoso(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
        finish()
    }

    fun cerrarPantalla() {
        finish()
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }
}
