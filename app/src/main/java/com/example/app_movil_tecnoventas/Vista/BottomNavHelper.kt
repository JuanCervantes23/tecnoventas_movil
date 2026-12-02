package com.example.app_movil_tecnoventas.Vista

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.app_movil_tecnoventas.Modelo.BolsaManager
import com.example.app_movil_tecnoventas.R

object BottomNavHelper {

    enum class Tab { INICIO, COMPRAR, BUSCAR, BOLSA, PERFIL }

    fun configurar(activity: Activity, tabActual: Tab) {
        val navInicio = activity.findViewById<LinearLayout>(R.id.navInicio) ?: return
        val navComprar = activity.findViewById<LinearLayout>(R.id.navComprar)
        val navBuscar = activity.findViewById<LinearLayout>(R.id.navBuscar)
        val navBolsa = activity.findViewById<LinearLayout>(R.id.navBolsa)
        val navPerfil = activity.findViewById<LinearLayout>(R.id.navPerfil)

        val colorActivo = ContextCompat.getColor(activity, R.color.tv_texto_principal)
        val colorInactivo = ContextCompat.getColor(activity, R.color.tv_texto_secundario)

        fun marcar(txtId: Int, iconId: Int, activo: Boolean) {
            val txt = activity.findViewById<TextView>(txtId)
            val icon = activity.findViewById<ImageView>(iconId)
            txt.setTextColor(if (activo) colorActivo else colorInactivo)
            txt.setTypeface(null, if (activo) Typeface.BOLD else Typeface.NORMAL)
            icon.setColorFilter(if (activo) colorActivo else colorInactivo)
        }

        marcar(R.id.txtNavInicio, R.id.iconNavInicio, tabActual == Tab.INICIO)
        marcar(R.id.txtNavComprar, R.id.iconNavComprar, tabActual == Tab.COMPRAR)
        marcar(R.id.txtNavBuscar, R.id.iconNavBuscar, tabActual == Tab.BUSCAR)
        marcar(R.id.txtNavBolsa, R.id.iconNavBolsa, tabActual == Tab.BOLSA)
        marcar(R.id.txtNavPerfil, R.id.iconNavPerfil, tabActual == Tab.PERFIL)

        actualizarBadgeBolsa(activity)

        navInicio.setOnClickListener {
            if (tabActual != Tab.INICIO) abrir(activity, MainActivity::class.java)
        }
        navComprar.setOnClickListener {
            if (tabActual != Tab.COMPRAR) abrir(activity, ComprarActivity::class.java)
        }
        navBuscar.setOnClickListener {
            if (tabActual != Tab.BUSCAR) abrir(activity, BuscarActivity::class.java)
        }
        navBolsa.setOnClickListener {
            if (tabActual != Tab.BOLSA) abrir(activity, BolsaActivity::class.java)
        }
        navPerfil.setOnClickListener {
            if (tabActual != Tab.PERFIL) abrir(activity, PerfilActivity::class.java)
        }
    }

    fun actualizarBadgeBolsa(activity: Activity) {
        val badge = activity.findViewById<TextView>(R.id.badgeNavBolsa) ?: return
        val total = BolsaManager(activity).totalArticulos()
        if (total > 0) {
            badge.visibility = View.VISIBLE
            badge.text = total.toString()
        } else {
            badge.visibility = View.GONE
        }
    }

    private fun abrir(activity: Activity, destino: Class<*>) {
        val intent = Intent(activity, destino)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
        activity.overridePendingTransition(0, 0)
    }
}
