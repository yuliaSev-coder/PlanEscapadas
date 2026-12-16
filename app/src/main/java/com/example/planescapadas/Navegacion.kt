package com.example.planescapadas

import android.content.Context
import android.content.Intent

object Navegacion {
    fun abrirDetalle(context: Context, plan: Plan) {
        val intento = Intent(context, DetalleActivity::class.java)
        intento.putExtra("TITULO", plan.titulo)
        // TODO EXAMEN B2: envía también la ciudad.
        intento.putExtra("CIUDAD", plan.ciudad)
        context.startActivity(intento)
    }
}
