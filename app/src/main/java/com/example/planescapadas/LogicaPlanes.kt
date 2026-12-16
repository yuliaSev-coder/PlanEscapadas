package com.example.planescapadas

object LogicaPlanes {

    fun esValido(titulo: String, ciudad: String): Boolean {
            // TODO EXAMEN A1
            return titulo.trim().length >= 3 && ciudad.isNotBlank()
        }

    fun filtrar(planes: List<Plan>, cons: String): List<Plan> {
            // TODO EXAMEN A2
            val q = cons.trim()
            if (q.isEmpty()) return planes
            return planes.filter {
                it.titulo.contains(q, ignoreCase = true) ||
                        it.ciudad.contains(q, ignoreCase = true)
            }
        }

}


