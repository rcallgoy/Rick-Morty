package com.example.rickandmortyapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Representa una pantalla disponible desde la barra inferior.
 *
 * Para una primera clase de Navigation compose usamos rutas String
 * Es deliberadamente sencillo para poder ver con claridad:
 *
 * ruta -> destino -> composable
 */
sealed class Pantalla(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
){

    data object Inicio : Pantalla(
        ruta = "Inicio",
        titulo = "Inicio",
        icono = Icons.Default.Home
    )

    data object Productos: Pantalla(
        ruta = "Productos",
        titulo = "Productos",
        icono = Icons.Default.ShoppingCart
    )

    data object Perfil : Pantalla(
        ruta = "Perfil",
        titulo = "Perfil",
        icono = Icons.Default.Person
    )

    companion object {
        /**
         * Lista utilizada para construir la barra inferior
         *
         * Gracias a esta evitamos repetir tres NavigationBarItem a mano
         */

        val barraInferior = listOf(
            Inicio,
            Productos,
            Perfil
        )
    }
}