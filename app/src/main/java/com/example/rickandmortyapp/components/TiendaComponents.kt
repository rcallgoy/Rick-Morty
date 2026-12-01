package com.example.rickandmortyapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rickandmortyapp.model.Producto
import com.example.rickandmortyapp.ui.theme.NeonAmarillo
import com.example.rickandmortyapp.ui.theme.NeonCian
import com.example.rickandmortyapp.ui.theme.NeonFondo
import com.example.rickandmortyapp.ui.theme.NeonFondoTarjeta
import com.example.rickandmortyapp.ui.theme.NeonMagenta
import com.example.rickandmortyapp.ui.theme.NeonTextoSecundario
import com.example.rickandmortyapp.ui.theme.NeonVerde
import com.example.rickandmortyapp.ui.theme.NeonVioleta

/// Colores de acento que se van alternando entre las tarjetas
private val acentosNeon = listOf(NeonCian, NeonMagenta, NeonVerde, NeonVioleta, NeonAmarillo)

/// Texto con halo luminoso del color indicado
private fun estiloNeon(color: Color, tamano: Int, peso: FontWeight = FontWeight.Bold) = TextStyle(
    color = color,
    fontSize = tamano.sp,
    fontWeight = peso,
    shadow = Shadow(color = color, offset = Offset.Zero, blurRadius = 18f)
)

@Composable
fun CabeceraTienda(cantidadCarrito: Int) {
    // Box sirve como contenedor de fondo para la cabecera
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(108.dp)
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF2A0845),
                        Color(0xFF6A0DAD),
                        Color(0xFF0B3D91)
                    )
                )
            )
    ) {
        // Línea neón inferior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.horizontalGradient(listOf(NeonMagenta, NeonCian, NeonVerde))
                )
        )

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Rick & Morty Store",
                modifier = Modifier.weight(1f),
                style = estiloNeon(Color.White, 28).copy(
                    shadow = Shadow(NeonMagenta, Offset.Zero, 24f)
                )
            )

            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar",
                    tint = NeonCian
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            Box(modifier = Modifier.size(40.dp)) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Carrito",
                    tint = NeonCian,
                    modifier = Modifier
                        .size(30.dp)
                        .align(Alignment.Center)
                )

                if (cantidadCarrito > 0) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .shadow(8.dp, CircleShape, ambientColor = NeonVerde, spotColor = NeonVerde)
                            .background(color = NeonVerde, shape = CircleShape)
                            .align(Alignment.TopEnd),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = cantidadCarrito.toString(),
                            color = NeonFondo,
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
    productos: List<Producto>,
    cantidadesPorProducto: Map<String, Int>,
    onAgregarProducto: (Producto) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }

        itemsIndexed(
            items = productos,
            key = { _, producto -> producto.nombre }
        ) { indice, producto ->
            ProductoCard(
                producto = producto,
                cantidadEnCarrito = cantidadesPorProducto[producto.nombre] ?: 0,
                acento = acentosNeon[indice % acentosNeon.size],
                onAgregar = { onAgregarProducto(producto) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ProductoCard(
    producto: Producto,
    cantidadEnCarrito: Int,
    acento: Color,
    onAgregar: () -> Unit
) {
    val forma = RoundedCornerShape(20.dp)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            // Halo de color alrededor de la tarjeta
            .shadow(14.dp, forma, ambientColor = acento, spotColor = acento)
            .border(1.5.dp, acento, forma),
        shape = forma,
        colors = CardDefaults.cardColors(containerColor = NeonFondoTarjeta)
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
                    .clip(RoundedCornerShape(16.dp))
                    .border(2.dp, acento, RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.nombre,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = producto.especie,
                    style = estiloNeon(acento, 15, FontWeight.SemiBold)
                )
                Text(
                    text = producto.descripcion,
                    fontSize = 14.sp,
                    color = NeonTextoSecundario
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = producto.precio,
                    style = estiloNeon(NeonVerde, 20)
                )

                // Cuántas veces se ha añadido este personaje al carrito
                if (cantidadEnCarrito > 0) {
                    Spacer(modifier = Modifier.height(6.dp))
                    ContadorEnCarrito(cantidad = cantidadEnCarrito, acento = acento)
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Botón de añadir con la cantidad en una burbuja
            Box {
                Button(
                    onClick = onAgregar,
                    modifier = Modifier.shadow(
                        10.dp, RoundedCornerShape(18.dp),
                        ambientColor = acento, spotColor = acento
                    ),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = acento,
                        contentColor = NeonFondo
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.AddShoppingCart,
                        contentDescription = "Añadir ${producto.nombre} al carrito",
                        modifier = Modifier.size(18.dp)
                    )
                }

                if (cantidadEnCarrito > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 6.dp, y = (-6).dp)
                            .size(22.dp)
                            .background(Color.White, CircleShape)
                            .border(2.dp, acento, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = cantidadEnCarrito.toString(),
                            color = NeonFondo,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

/// Etiqueta "x3 en el carrito"
@Composable
private fun ContadorEnCarrito(cantidad: Int, acento: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(acento.copy(alpha = 0.15f))
            .border(1.dp, acento, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.ShoppingCart,
            contentDescription = null,
            tint = acento,
            modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = "x$cantidad en el carrito",
            color = acento,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
