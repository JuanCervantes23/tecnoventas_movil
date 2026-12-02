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
import com.example.app_movil_tecnoventas.Modelo.dataFavoritoProducto
import com.example.app_movil_tecnoventas.R
import com.example.app_movil_tecnoventas.utils.FormatUtils

class FavoritoAdaptador(
    private var lista: List<dataFavoritoProducto>,
    private val alClicProducto: (dataFavoritoProducto) -> Unit,
    private val alClicQuitar: (dataFavoritoProducto) -> Unit
) : RecyclerView.Adapter<FavoritoAdaptador.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProducto: ImageView = view.findViewById(R.id.imgProdFavorito)
        val txtMarca: TextView = view.findViewById(R.id.txtMarcaFavorito)
        val txtNombre: TextView = view.findViewById(R.id.txtNombreFavorito)
        val txtPrecio: TextView = view.findViewById(R.id.txtPrecioFavorito)
        val btnQuitar: ImageButton = view.findViewById(R.id.btnQuitarFavorito)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_favorito, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]

        holder.txtMarca.text = item.marca
        holder.txtNombre.text = item.nombre
        val precio = if (item.precioFinal > 0) item.precioFinal else item.precioUnitario
        holder.txtPrecio.text = FormatUtils.formatoMXN(precio)

        Glide.with(holder.itemView.context)
            .load(RetrofitCliente.urlImagen(item.imagen))
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .transform(FitCenter(), RoundedCorners(24))
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(holder.imgProducto)

        // Todos los productos de esta lista son favoritos: estrella amarilla
        holder.btnQuitar.setColorFilter(
            ContextCompat.getColor(holder.itemView.context, R.color.tv_estrella_activa)
        )
        holder.btnQuitar.isEnabled = true

        holder.itemView.setOnClickListener { alClicProducto(item) }
        holder.btnQuitar.setOnClickListener {
            // Evita dobles toques mientras responde la API
            holder.btnQuitar.isEnabled = false
            holder.btnQuitar.setColorFilter(
                ContextCompat.getColor(holder.itemView.context, R.color.tv_estrella_inactiva)
            )
            alClicQuitar(item)
        }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<dataFavoritoProducto>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }

    fun eliminarProducto(noSerie: String) {
        val indice = lista.indexOfFirst { it.noSerie == noSerie }
        if (indice >= 0) {
            lista = lista.filterIndexed { i, _ -> i != indice }
            notifyItemRemoved(indice)
        }
    }

    fun restaurarProducto(noSerie: String) {
        val indice = lista.indexOfFirst { it.noSerie == noSerie }
        if (indice >= 0) notifyItemChanged(indice)
    }
}
