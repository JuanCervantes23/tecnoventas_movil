package com.example.app_movil_tecnoventas.Adaptador

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.bitmap.FitCenter
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.example.app_movil_tecnoventas.Modelo.RetrofitCliente
import com.example.app_movil_tecnoventas.Modelo.dataProducto
import com.example.app_movil_tecnoventas.R
import java.text.NumberFormat
import java.util.Locale

class ProductoHorizontalAdaptador(
    private var lista: List<dataProducto>,
    private val alClicProducto: (dataProducto) -> Unit,
    private val alClicFavorito: ((dataProducto) -> Unit)? = null
) : RecyclerView.Adapter<ProductoHorizontalAdaptador.ViewHolder>() {

    // Números de serie que el cliente tiene en favoritos (estrella amarilla)
    private val seriesFavoritas: MutableSet<String> = mutableSetOf()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProducto: ImageView = view.findViewById(R.id.imgProdHorizontal)
        val btnFavorito: ImageButton = view.findViewById(R.id.btnFavHorizontal)
        val txtCategoria: TextView = view.findViewById(R.id.txtCatProdHorizontal)
        val txtNombre: TextView = view.findViewById(R.id.txtNombreProdHorizontal)
        val txtPrecio: TextView = view.findViewById(R.id.txtPrecioProdHorizontal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto_horizontal, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "MX"))

        holder.txtCategoria.text = item.categoria
        holder.txtNombre.text = item.nombre
        holder.txtPrecio.text = formato.format(item.precio)

        Glide.with(holder.itemView.context)
            .load(RetrofitCliente.urlImagen(item.imagen))
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .transform(FitCenter(), RoundedCorners(24))
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(holder.imgProducto)

        holder.itemView.setOnClickListener { alClicProducto(item) }

        val accionFavorito = alClicFavorito
        if (accionFavorito == null) {
            holder.btnFavorito.visibility = View.GONE
        } else {
            holder.btnFavorito.visibility = View.VISIBLE
            pintarEstrella(holder.btnFavorito, seriesFavoritas.contains(item.noSerie))
            holder.btnFavorito.setOnClickListener {
                // Cambio visual inmediato; el presentador confirma o revierte con la API
                marcarFavorito(item.noSerie, !seriesFavoritas.contains(item.noSerie))
                accionFavorito(item)
            }
        }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<dataProducto>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }

    fun actualizarFavoritos(series: Set<String>) {
        seriesFavoritas.clear()
        seriesFavoritas.addAll(series)
        notifyDataSetChanged()
    }

    fun marcarFavorito(noSerie: String, esFavorito: Boolean) {
        if (esFavorito) seriesFavoritas.add(noSerie) else seriesFavoritas.remove(noSerie)
        val indice = lista.indexOfFirst { it.noSerie == noSerie }
        if (indice >= 0) notifyItemChanged(indice)
    }

    private fun pintarEstrella(boton: ImageButton, esFavorito: Boolean) {
        val color = if (esFavorito) R.color.tv_estrella_activa else R.color.tv_estrella_inactiva
        boton.setColorFilter(ContextCompat.getColor(boton.context, color))
        boton.contentDescription = if (esFavorito) "Quitar de favoritos" else "Agregar a favoritos"
    }
}
