package com.example.rickandmortyapp.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.tooling.preview.Preview
import com.example.rickandmortyapp.screens.HomeScreen
import com.example.rickandmortyapp.screens.ProductosScreen
import com.example.rickandmortyapp.screens.ProductosViewModel
import com.example.rickandmortyapp.screens.PerfilScreen

@Composable
@Preview(showBackground = true)
fun RickAndMortyApp() {

    /**
     * VIEWMODEL COMPARTIDO
     *
     * Se crea aquí, fuera del NavHost, para que su ciclo de vida sea el de
     * la Activity. Así Inicio y Productos comparten la misma cantidadCarrito:
     *  - Productos la modifica (a través de eventos al ViewModel)
     *  - Inicio la muestra
     */
    val productosViewModel: ProductosViewModel = viewModel()
    val productosUiState by productosViewModel.uiState.collectAsStateWithLifecycle()

    /**
     * Controlador de navegacion
     *
     * rememberNavContorller() conserva el estado de navegacion mientras
     * compose recompone la interfaz
     */
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            BarraNavegacionInferior(
                navController = navController
            )
        }
    ) { paddingScaffold ->
        /**
         * NavHost es el mapa de navegacion
         *
         * startDestination indica que pantalla se muestra al arrancar la app
         */
        NavHost(
            navController = navController,
            startDestination = Pantalla.Productos.ruta,
            modifier = Modifier.padding(paddingScaffold)
        )
        {
            /**
             * DESTINO 1 : INICIO
             */
            composable(
                route = Pantalla.Inicio.ruta
            ) {
                HomeScreen(
                    cantidadCarrito = productosUiState.cantidadCarrito,
                    onVerProductos = {
                        navController.navigate(route = Pantalla.Productos.ruta){
                            launchSingleTop = true
                        }

                    }
                )

            }
            /**
             * DESTINO 2: INICIO
             */
            composable(
                route = Pantalla.Productos.ruta
            ) {

                // La pantalla obtiene su estado y envía sus eventos al ViewModel
                ProductosScreen(
                    viewModel = productosViewModel
                )

            }

            /**
             * DESTINO 3: PERFIL
             */
            composable(
                route = Pantalla.Perfil.ruta
            ) { PerfilScreen()

            }

        }

    }
}

@Composable
fun BarraNavegacionInferior(navController: NavHostController) {
    androidx.compose.material3.NavigationBar {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        Pantalla.barraInferior.forEach { pantalla ->
            NavigationBarItem(
                selected = currentRoute == pantalla.ruta,
                onClick = {
                    navController.navigate(pantalla.ruta) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = pantalla.icono,
                        contentDescription = pantalla.titulo
                    )
                },
                label = {
                    Text(pantalla.titulo)
                }
            )
        }
    }
}