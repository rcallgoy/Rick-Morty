package com.example.rickandmortyapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Estado de la pestaña Inicio: los textos que muestra la portada.
 */
data class HomeUiState(
    val titulo: String = "Rick\nand Morty",
    val subtitulo: String = "Viaja entre dimensiones",
    val textoBoton: String = "Comenzar",
)

/**
 * ViewModel de la pestaña Inicio.
 *
 * Proporciona el contenido de la portada. La navegación al pulsar
 * "Comenzar" NO está aquí: la resuelve la capa de navegación.
 */
class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
}
