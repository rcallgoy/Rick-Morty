package com.example.rickandmortyapp

import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rickandmortyapp.navigation.RickAndMortyApp
import com.example.rickandmortyapp.ui.theme.RickAndMortyAppTheme
/*

/// CLASE PRODUCTO
data class Producto(
    /// Documenta que este Int tiene que ser un recurso de imagen
    @DrawableRes val imagen: Int,
    val nombre: String,
    val especie: String,
    val descripcion: String,
    val precio: String,
)

/// DATOS DE DEMOSTRACIÓN
private val productosDemo = listOf(
    Producto(
        imagen = R.drawable.rick_sanchez,
        nombre = "Rick Sanchez",
        especie = "Humano",
        descripcion = "Científico Interdimensional",
        precio = "9,99€",
    ),
    Producto(
        imagen = R.drawable.morty_smith,
        nombre = "Morty Smith",
        especie = "Humano",
        descripcion = "Acompañante",
        precio = "9,99€",
    ),
    Producto(
        imagen = R.drawable.summer_smith,
        nombre = "Summer Smith",
        especie = "Humano",
        descripcion = "Estudiante",
        precio = "9,99€",
    ),
    Producto(
        imagen = R.drawable.beth_smith,
        nombre = "Beth Smith",
        especie = "Humano",
        descripcion = "Veterinaria",
        precio = "11,99€",
    ),
    Producto(
        imagen = R.drawable.mr_meeseeks,
        nombre = "Mr. Meeseeks",
        especie = "Ser Artificial",
        descripcion = "Existe para ayudar",
        precio = "14,99€",
    ),
)
*/
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RickAndMortyAppTheme {
                Surface(
                    // Ocupamos toda la pantalla
                    modifier = Modifier.fillMaxSize(),
                    // Aplicamos color de fondo
                    color = Color(0xFFF4F6FA)
                ) {
                    // Lanzamos el Composable principal de nuestra app.
                    RickAndMortyApp()
                }
            }
        }
    }
}

/*
@Composable
@Preview(showBackground = true)
fun RickAndMortyApp() {
    var cantidadCarrito by remember {
        mutableStateOf(0)
    }


    // Scaffold nos ayuda a separar contenido y navegación inferior
    Scaffold(
        // Definimos la barra inferior
        bottomBar = {
            /// Dibujamos nuestra barra de navegación
            BarraNavegacionInferior()
        }
    ) { paddingScaffold ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingScaffold)
        ) {
            CabeceraTienda(
                // Le pasamos el número actual de productos
                cantidadCarrito = cantidadCarrito
            )

            /// Dibujar la lista de productos
            ListaProductos(
                productos = productosDemo,

                // Definimos lo que pasará al pulsar "Añadir".
                onAgregarProducto = {

                    // Incrementar el estado.
                    cantidadCarrito++
                }
            )

        }

    }

}



*/