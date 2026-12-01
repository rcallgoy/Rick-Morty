package com.example.rickandmortyapp.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rickandmortyapp.ui.PantallaPerfil
import com.example.rickandmortyapp.viewmodel.PerfilViewModel

/**
 * Vista de la pestaña Perfil.
 *
 * Observa el estado de PerfilViewModel, lo pinta con PantallaPerfil
 * y reenvía al ViewModel las acciones del usuario.
 */
@Composable
fun PerfilScreen(
    viewModel: PerfilViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PantallaPerfil(
        usuario = uiState.usuario,
        estadisticas = uiState.estadisticas,
        opciones = uiState.opciones,
        onOpcionClick = viewModel::onOpcionSeleccionada,
        onEditarFotoClick = viewModel::onEditarFoto,
        onCerrarSesionClick = viewModel::onCerrarSesion
    )
}
