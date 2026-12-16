package com.example.planescapadas

import kotlinx.coroutines.delay

class CatalogoRepository(private val api: CatalogoApi = CatalogoServicio.api) {
    suspend fun buscar(consulta: String, uid: String): List<Plan> {
        delay(700) // Demora de demostración para que se aprecie el estado de carga.
        return api.buscar(consulta).map { dto ->
            // TODO EXAMEN D1: completa la conversión de ciudad y foto.
            Plan(titulo = dto.title, ciudad = dto.city, fotoUrl = dto.image, userId = uid)
        }
    }
}
