package com.example.rickandmortyapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rickandmortyapp.components.CabeceraTienda
import com.example.rickandmortyapp.components.ListaProductos
import com.example.rickandmortyapp.data.productosDemo
import com.example.rickandmortyapp.model.Producto

/**
 * Versión con estado: conecta la pantalla con el ViewModel.
 *
 * Observa el StateFlow y traduce las acciones del usuario en eventos
 * hacia el ViewModel.
 */
@Composable
fun ProductosScreen(
    viewModel: ProductosViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ProductosContent(
        uiState = uiState,
        onTextoBusquedaChange = viewModel::onTextoBusquedaChange,
        onAgregarProducto = viewModel::onAgregarProducto
    )
}

/**
 * Versión sin estado: solo pinta lo que recibe y emite eventos.
 * Se puede previsualizar sin ViewModel.
 */
@Composable
fun ProductosContent(
    uiState: ProductosUiState,
    onTextoBusquedaChange: (String) -> Unit,
    onAgregarProducto: (Producto) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        CabeceraTienda(
            cantidadCarrito = uiState.cantidadCarrito
        )

        OutlinedTextField(
            value = uiState.textoBusqueda,
            onValueChange = onTextoBusquedaChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            placeholder = { Text("Buscar por nombre o especie") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null
                )
            },
            singleLine = true
        )

        ListaProductos(
            productos = uiState.productosFiltrados,
            onAgregarProducto = onAgregarProducto
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductosContentPreview() {
    ProductosContent(
        uiState = ProductosUiState(
            textoBusqueda = "",
            productosFiltrados = productosDemo,
            cantidadCarrito = 2
        ),
        onTextoBusquedaChange = {},
        onAgregarProducto = {}
    )
}
