package com.example.rickandmortyapp.screens

import androidx.lifecycle.ViewModel
import com.example.rickandmortyapp.data.productosDemo
import com.example.rickandmortyapp.model.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel de la pantalla de Productos.
 *
 * Gestiona:
 *  - textoBusqueda
 *  - lista filtrada
 *  - cantidadCarrito
 *
 * De momento lee directamente los datos locales (productosDemo);
 * todavía no hay Repository.
 */
class ProductosViewModel : ViewModel() {

    // Fuente completa de productos (más adelante vendrá de un Repository)
    private val todosLosProductos: List<Producto> = productosDemo

    // Estado mutable privado: solo el ViewModel puede modificarlo
    private val _uiState = MutableStateFlow(
        ProductosUiState(productosFiltrados = todosLosProductos)
    )

    // Estado público de solo lectura que observa la UI
    val uiState: StateFlow<ProductosUiState> = _uiState.asStateFlow()

    fun onTextoBusquedaChange(texto: String) {
        _uiState.update { estado ->
            estado.copy(
                textoBusqueda = texto,
                productosFiltrados = filtrar(texto)
            )
        }
    }

    fun onAgregarProducto(producto: Producto) {
        _uiState.update { estado ->
            estado.copy(cantidadCarrito = estado.cantidadCarrito + 1)
        }
    }

    private fun filtrar(texto: String): List<Producto> {
        val consulta = texto.trim()
        if (consulta.isEmpty()) return todosLosProductos
        return todosLosProductos.filter { producto ->
            producto.nombre.contains(consulta, ignoreCase = true) ||
                producto.especie.contains(consulta, ignoreCase = true)
        }
    }
}
