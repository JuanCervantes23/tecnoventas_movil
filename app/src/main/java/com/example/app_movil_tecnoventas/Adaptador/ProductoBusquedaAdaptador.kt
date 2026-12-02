package com.example.app_movil_tecnoventas.Adaptador

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.app_movil_tecnoventas.Modelo.RetrofitCliente
import com.example.app_movil_tecnoventas.Modelo.dataProducto
import com.example.app_movil_tecnoventas.R
import java.text.NumberFormat
import java.util.Locale

class ProductoBusquedaAdaptador(
    private var lista: List<dataProducto>,
    private val alClicProducto: (dataProducto) -> Unit
) : RecyclerView.Adapter<ProductoBusquedaAdaptador.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProducto: ImageView = view.findViewById(R.id.imgProdBusqueda)
        val txtMarcaCat: TextView = view.findViewById(R.id.txtMarcaCatBusqueda)
        val txtNombre: TextView = view.findViewById(R.id.txtNombreBusqueda)
        val txtDescripcion: TextView = view.findViewById(R.id.txtDescBusqueda)
        val txtPrecio: TextView = view.findViewById(R.id.txtPrecioBusqueda)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto_busqueda, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "MX"))

        holder.txtMarcaCat.text = "${item.marca} • ${item.categoria}"
        holder.txtNombre.text = item.nombre
        holder.txtDescripcion.text = item.descripcion
        holder.txtPrecio.text = "${formato.format(item.precio)} MXN"

        Glide.with(holder.itemView.context)
            .load(RetrofitCliente.urlImagen(item.imagen))
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(holder.imgProducto)

        holder.itemView.setOnClickListener { alClicProducto(item) }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<dataProducto>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}
