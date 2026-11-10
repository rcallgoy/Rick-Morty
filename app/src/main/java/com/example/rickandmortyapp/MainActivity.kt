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
import com.example.rickandmortyapp.ui.theme.RickAndMortyAppTheme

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

@Composable
fun CabeceraTienda(cantidadCarrito: Int) {
    // Box sirve como contenedor de fondo para la cabecera
    Box(
        // Configuramos tamaño y fondo
        modifier = Modifier
            .fillMaxWidth()
            .height(108.dp)
            .background(
                Brush.horizontalGradient(
                    // Dos tonos oscuros para recordar la referencia visual.
                    colors = listOf(
                        Color(0xFF0A1A33),
                        Color(0xFF164762)
                    )
                )
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),

            // Alineamos verticalmente al centro.
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Titulo Principal
            Text(
                text = "Rick & Morty Store",
                modifier = Modifier.weight(1f),
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            IconButton(
                onClick = { }
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar",
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            Box(
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Carrito",
                    tint = Color.White,
                    modifier = Modifier
                        .size(30.dp)
                        .align(Alignment.Center)
                )

                // El contador solo aparece si hay productos
                if (cantidadCarrito > 0) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .background(
                                color = Color(0xFF19c463),
                                shape = RoundedCornerShape(percent = 50)
                            )

                            // La colocamos arriba a la derecha
                            .align(Alignment.TopEnd),

                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = cantidadCarrito.toString(),
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                }
            }
        }
    }
}

@Composable
fun ListaProductos(
    // Lista que queremos dibujar.
    productos: List<Producto>,

    // Callback que se ejecuta al pulsar el botón de una tarjeta.
    onAgregarProducto: (Producto) -> Unit
) {
    // LazyColumn es la solución habitual para listas verticales.
    LazyColumn(

        // La lista ocupa todo el espacio restante.
        modifier = Modifier

            // Ancho completo.
            .fillMaxWidth()

            // Alto disponible.
            .fillMaxSize()

            // Margen lateral.
            .padding(horizontal = 12.dp),

        // Dejamos separación entre tarjetas.
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        // Añadimos espacio al principio.
        item {

            // Separación superior.
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Recorremos la lista.
        items(

            // Datos que queremos mostrar.
            items = productos,

            // Una key estable ayuda a Compose a identificar cada elemento.
            key = { producto -> producto.nombre }
        ) { producto ->

            // Por cada objeto Producto dibujamos una tarjeta reutilizable
            ProductoCard(
                // Pasamos el objeto actual
                producto = producto,
                // Cuando el botón se pulse...
                onAgregar = {
                    onAgregarProducto(producto)
                }
            )

        }
    }
}


@Composable
fun ProductoCard(
    // Información del producto
    producto: Producto,

    // Acción al pulsar el botón
    onAgregar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )


    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = producto.imagen),

                contentDescription = "Imagen de ${producto.nombre}",

                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp)),

                contentScale = ContentScale.Crop

            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(

                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = producto.nombre,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0D131F)
                )

                Text(
                    text = producto.especie,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF424B59)
                )
                Text(
                    text = producto.descripcion,
                    fontSize = 14.sp,
                    color = Color(0xFF505665)
                )
                Spacer(
                    modifier = Modifier.width(15.dp)
                )
                Text(
                    text = producto.precio,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF437343)
                )

            }

            Spacer(
                modifier = Modifier.width(8.dp))
            Button(
                onClick = onAgregar,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF437343)
                )
            ) {
                Icon(

                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )

            }

        }

    }

}

@Composable
fun BarraNavegacionInferior() {
    // Contenedr Material para navegación inferior
    NavigationBar(
        // Fondo blanco.
    ) {
        NavigationBarItem(
            // No es la pestaña activa.
            selected = false,

            // Todavía no implementamos navegación
            onClick = { },

            // Icono de la opción
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Inicio"
                )
            },

            // Texto debajo del icono
            label = {
                Text("Inicio")
            }
        )
        NavigationBarItem(
            // No es la pestaña activa.
            selected = true,

            // Todavía no implementamos navegación
            onClick = { },

            // Icono de la opción
            icon = {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Productos"
                )
            },

            // Texto debajo del icono
            label = {
                Text("Productos")
            }
        )
        NavigationBarItem(
            // No es la pestaña activa.
            selected = false,

            // Todavía no implementamos navegación
            onClick = { },

            // Icono de la opción
            icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Perfil"
                )
            },

            // Texto debajo del icono
            label = {
                Text("Perfil")
            }
        )
    }
}

