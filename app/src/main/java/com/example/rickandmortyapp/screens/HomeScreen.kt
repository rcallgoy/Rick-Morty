package com.example.rickandmortyapp.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rickandmortyapp.PantallaInicio
import com.example.rickandmortyapp.viewmodel.HomeViewModel

/**
 * Vista de la pestaña Inicio.
 *
 * Observa el estado de HomeViewModel y lo pinta con PantallaInicio.
 * La navegación llega como callback (onVerProductos): la decide el NavHost.
 *
 * cantidadCarrito se mantiene en la firma: llega del estado compartido
 * de ProductosViewModel.
 */
@Composable
fun HomeScreen(
    cantidadCarrito: Int,
    onVerProductos: () -> Unit,
    viewModel: HomeViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PantallaInicio(
        titulo = uiState.titulo,
        subtitulo = uiState.subtitulo,
        textoBoton = uiState.textoBoton,
        onComenzarClick = onVerProductos
    )
}
