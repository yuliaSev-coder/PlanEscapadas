package com.example.planescapadas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EstadoCatalogo(val datos: List<Plan> = emptyList(), val cargando: Boolean = false, val error: String? = null)

class CatalogoViewModel : ViewModel() {
    private val repo = CatalogoRepository()
    private val _estado = MutableStateFlow(EstadoCatalogo())
    val estado = _estado.asStateFlow()

    fun buscar(consulta: String) = viewModelScope.launch {
        // TODO EXAMEN D2: activa la carga y limpia los datos/error anteriores.
        _estado.value = EstadoCatalogo(cargando = true)
        try {
            val datos = repo.buscar(consulta, "demo")
            _estado.value = EstadoCatalogo(datos = datos)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // TODO EXAMEN D2: estado final de error, sin carga.
            _estado.value = EstadoCatalogo(cargando = false,error = "No se pudo cargar el catálogo")
        }
    }
}
