package com.example.rickandmortyapp.screens

import com.example.rickandmortyapp.model.Producto

/**
 * Estado inmutable de la pantalla de Productos.
 *
 * La UI solo lee este objeto; cualquier cambio se pide al ViewModel
 * mediante eventos, y el ViewModel emite un nuevo ProductosUiState.
 */
data class ProductosUiState(
    val textoBusqueda: String = "",
    val productosFiltrados: List<Producto> = emptyList(),
    val cantidadCarrito: Int = 0,
)
