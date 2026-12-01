package com.example.rickandmortyapp.navigation

import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController

/**
 * Acciones de navegación de la app.
 *
 * Toda la lógica de "cómo se navega" vive aquí, separada de los ViewModels
 * (lógica de negocio) y de las pantallas (interfaz).
 */

/**
 * Navega a una pestaña de la barra inferior conservando su estado:
 *  - popUpTo(inicio) + saveState: no se apilan pestañas y se guarda la que se deja.
 *  - launchSingleTop: no se duplica el destino si ya está arriba.
 *  - restoreState: al volver a una pestaña se recupera su estado (y su ViewModel).
 */
fun NavHostController.navegarAPestana(ruta: String) {
    navigate(ruta) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
