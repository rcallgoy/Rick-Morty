package com.example.rickandmortyapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rickandmortyapp.components.CabeceraTienda
import com.example.rickandmortyapp.components.ListaProductos
import com.example.rickandmortyapp.data.productosDemo
import com.example.rickandmortyapp.model.Producto
import com.example.rickandmortyapp.ui.theme.NeonCian
import com.example.rickandmortyapp.ui.theme.NeonFondo
import com.example.rickandmortyapp.ui.theme.NeonFondoTarjeta
import com.example.rickandmortyapp.ui.theme.NeonRojo
import com.example.rickandmortyapp.ui.theme.NeonTextoSecundario
import com.example.rickandmortyapp.ui.theme.NeonVioleta
import com.example.rickandmortyapp.viewmodel.ProductosUiState
import com.example.rickandmortyapp.viewmodel.ProductosViewModel

/**
 * Vista con estado: conecta la pestaña con ProductosViewModel.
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
 * Vista sin estado: solo pinta lo que recibe y emite eventos.
 * Se puede previsualizar sin ViewModel.
 */
@Composable
fun ProductosContent(
    uiState: ProductosUiState,
    onTextoBusquedaChange: (String) -> Unit,
    onAgregarProducto: (Producto) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeonFondo)
    ) {
        CabeceraTienda(
            cantidadCarrito = uiState.cantidadCarrito
        )

        OutlinedTextField(
            value = uiState.textoBusqueda,
            onValueChange = onTextoBusquedaChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            placeholder = { Text("Buscar por nombre o especie") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(50),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedContainerColor = NeonFondoTarjeta,
                unfocusedContainerColor = NeonFondoTarjeta,
                focusedBorderColor = NeonCian,
                unfocusedBorderColor = NeonVioleta,
                cursorColor = NeonCian,
                focusedLeadingIconColor = NeonCian,
                unfocusedLeadingIconColor = NeonVioleta,
                focusedPlaceholderColor = NeonTextoSecundario,
                unfocusedPlaceholderColor = NeonTextoSecundario
            )
        )

        when {
            // Estado de carga
            uiState.estaCargando -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = NeonCian)
            }

            // Estado de error
            uiState.error != null -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = uiState.error, color = NeonRojo)
            }

            // Estado con contenido
            else -> ListaProductos(
                productos = uiState.productosFiltrados,
                cantidadesPorProducto = uiState.cantidadesPorProducto,
                onAgregarProducto = onAgregarProducto
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductosContentPreview() {
    ProductosContent(
        uiState = ProductosUiState(
            textoBusqueda = "",
            productosFiltrados = productosDemo,
            cantidadesPorProducto = mapOf("Rick Sanchez" to 2, "Mr. Meeseeks" to 1),
            cantidadCarrito = 3
        ),
        onTextoBusquedaChange = {},
        onAgregarProducto = {}
    )
}
