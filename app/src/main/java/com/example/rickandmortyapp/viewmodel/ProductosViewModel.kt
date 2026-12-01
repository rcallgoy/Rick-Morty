package com.example.rickandmortyapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.rickandmortyapp.data.productosDemo
import com.example.rickandmortyapp.model.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado inmutable de la pestaña Productos.
 *
 * - estaCargando / error: preparados para cuando los datos vengan de una fuente
 *   que pueda tardar o fallar (API, base de datos...).
 * - cantidadesPorProducto: veces que se ha añadido cada personaje,
 *   indexado por nombre (el mismo identificador que usa la lista).
 * - cantidadCarrito: total de unidades del carrito (suma de las anteriores).
 */
data class ProductosUiState(
    val estaCargando: Boolean = false,
    val error: String? = null,
    val textoBusqueda: String = "",
    val productosFiltrados: List<Producto> = emptyList(),
    val cantidadesPorProducto: Map<String, Int> = emptyMap(),
    val cantidadCarrito: Int = 0,
)

/**
 * ViewModel de la pestaña Productos.
 *
 * Gestiona la carga de productos, la búsqueda (texto + lista filtrada)
 * y la cantidad del carrito. Todavía no hay Repository: lee productosDemo.
 */
class ProductosViewModel : ViewModel() {

    // Lista completa; la filtrada se calcula a partir de ella
    private var todosLosProductos: List<Producto> = emptyList()

    // Estado mutable privado: solo el ViewModel puede modificarlo
    private val _uiState = MutableStateFlow(ProductosUiState())

    // Estado público de solo lectura que observa la UI
    val uiState: StateFlow<ProductosUiState> = _uiState.asStateFlow()

    init {
        cargarProductos()
    }

    fun cargarProductos() {
        _uiState.update { it.copy(estaCargando = true, error = null) }

        runCatching { productosDemo }
            .onSuccess { productos ->
                todosLosProductos = productos
                _uiState.update { estado ->
                    estado.copy(
                        estaCargando = false,
                        productosFiltrados = filtrar(estado.textoBusqueda)
                    )
                }
            }
            .onFailure {
                _uiState.update { estado ->
                    estado.copy(
                        estaCargando = false,
                        error = "No se pudieron cargar los productos"
                    )
                }
            }
    }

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
            val actual = estado.cantidadesPorProducto[producto.nombre] ?: 0
            val nuevasCantidades = estado.cantidadesPorProducto +
                (producto.nombre to actual + 1)
            estado.copy(
                cantidadesPorProducto = nuevasCantidades,
                cantidadCarrito = nuevasCantidades.values.sum()
            )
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
