package com.example.rickandmortyapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.rickandmortyapp.data.estadisticasDemo
import com.example.rickandmortyapp.data.opcionesPerfilDemo
import com.example.rickandmortyapp.data.usuarioDemo
import com.example.rickandmortyapp.model.EstadisticasPerfil
import com.example.rickandmortyapp.model.OpcionPerfil
import com.example.rickandmortyapp.model.TipoOpcionPerfil
import com.example.rickandmortyapp.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Estado de la pestaña Perfil.
 */
data class PerfilUiState(
    val usuario: Usuario = usuarioDemo,
    val estadisticas: EstadisticasPerfil = estadisticasDemo,
    val opciones: List<OpcionPerfil> = opcionesPerfilDemo,
)

/**
 * ViewModel de la pestaña Perfil.
 *
 * Expone los datos del usuario, sus estadísticas y las secciones del menú
 * (pedidos, favoritos, direcciones, métodos de pago y ajustes).
 * Los eventos están preparados para añadir funcionalidad más adelante;
 * de momento, igual que antes, no hacen nada.
 */
class PerfilViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PerfilUiState())
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()

    fun onOpcionSeleccionada(tipo: TipoOpcionPerfil) {
        when (tipo) {
            TipoOpcionPerfil.PEDIDOS -> Unit       // Pendiente: mis pedidos
            TipoOpcionPerfil.FAVORITOS -> Unit     // Pendiente: favoritos
            TipoOpcionPerfil.DIRECCIONES -> Unit   // Pendiente: direcciones
            TipoOpcionPerfil.METODOS_PAGO -> Unit  // Pendiente: métodos de pago
            TipoOpcionPerfil.AJUSTES -> Unit       // Pendiente: ajustes
        }
    }

    fun onEditarFoto() {
        // Pendiente: cambiar foto de perfil
    }

    fun onCerrarSesion() {
        // Pendiente: cerrar sesión
    }
}
