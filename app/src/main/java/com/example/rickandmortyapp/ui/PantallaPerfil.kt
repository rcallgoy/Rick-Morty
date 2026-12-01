package com.example.rickandmortyapp.ui

import com.example.rickandmortyapp.R


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/// COLORES DE LA PANTALLA DE PERFIL
private val AzulNoche = Color(0xFF0A1A33)
private val AzulPetroleo = Color(0xFF164762)
private val VerdePerfil = Color(0xFF97CE4C)
private val FondoPerfil = Color(0xFFF4F6FA)
private val RojoSalir = Color(0xFFD64545)

/// CLASE OPCIÃ“N DEL MENÃš DE PERFIL
data class OpcionPerfil(
    val icono: ImageVector,
    val titulo: String,
    val subtitulo: String,
)

/// DATOS DE DEMOSTRACIÃ“N DEL MENÃš
private val opcionesDemo = listOf(
    OpcionPerfil(Icons.Default.ShoppingBag, "Mis pedidos", "Consulta tus compras"),
    OpcionPerfil(Icons.Default.Favorite, "Favoritos", "Personajes guardados"),
    OpcionPerfil(Icons.Default.LocationOn, "Direcciones", "Tierra C-137"),
    OpcionPerfil(Icons.Default.CreditCard, "Metodos de pago", "Tarjeta acabada en 4242"),
    OpcionPerfil(Icons.Default.Settings, "Ajustes", "Notificaciones y privacidad"),
)

/// PANTALLA DE PERFIL (solo diseÃ±o, todavÃ­a sin navegaciÃ³n)
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun PantallaPerfil() {
    // Column con scroll por si el contenido no cabe en pantallas pequeÃ±as
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPerfil)
            .verticalScroll(rememberScrollState())
    ) {
        // 1. Cabecera con degradado, avatar y nombre
        CabeceraPerfil()

        // 2. Tarjeta con estadÃ­sticas (se monta un poco sobre la cabecera)
        TarjetaEstadisticas(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .offset(y = (-36).dp)
        )

        // 3. Lista de opciones del perfil
        MenuOpcionesPerfil(
            opciones = opcionesDemo,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .offset(y = (-20).dp)
        )

        // 4. BotÃ³n de cerrar sesiÃ³n (de momento no hace nada)
        BotonCerrarSesion(onClick = { })

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun CabeceraPerfil() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(AzulNoche, AzulPetroleo)
                ),
                // Solo redondeamos las esquinas de abajo
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
            )
            .statusBarsPadding()
            .padding(top = 24.dp, bottom = 60.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // TÃ­tulo de la secciÃ³n
            Text(
                text = "Mi perfil",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Avatar con botÃ³n de editar en la esquina
            Box {
                Image(
                    painter = painterResource(id = R.drawable.morty_smith),
                    contentDescription = "Foto de perfil",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(110.dp)
                        .clip(CircleShape)
                        .border(4.dp, VerdePerfil, CircleShape)
                        .background(Color.White)
                )

                // PequeÃ±o cÃ­rculo con el icono de editar
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .align(Alignment.BottomEnd)
                        .clip(CircleShape)
                        .background(VerdePerfil)
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar foto",
                        tint = AzulNoche,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Nombre del usuario
            Text(
                text = "Morty Smith",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            // Correo del usuario
            Text(
                text = "morty@citadel.com",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun TarjetaEstadisticas(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DatoEstadistica(valor = "12", etiqueta = "Pedidos")
            SeparadorVertical()
            DatoEstadistica(valor = "5", etiqueta = "Favoritos")
            SeparadorVertical()
            DatoEstadistica(valor = "340", etiqueta = "Puntos")
        }
    }
}

@Composable
fun DatoEstadistica(valor: String, etiqueta: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = valor,
            color = AzulNoche,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = etiqueta,
            color = Color.Gray,
            fontSize = 13.sp
        )
    }
}

@Composable
fun SeparadorVertical() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(36.dp)
            .background(Color.LightGray)
    )
}

@Composable
fun MenuOpcionesPerfil(
    opciones: List<OpcionPerfil>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        // Recorremos las opciones y ponemos una lÃ­nea entre cada una
        opciones.forEachIndexed { indice, opcion ->
            FilaOpcionPerfil(opcion = opcion, onClick = { })

            if (indice < opciones.lastIndex) {
                HorizontalDivider(
                    modifier = Modifier.padding(start = 72.dp, end = 16.dp),
                    color = Color(0xFFEDEFF3)
                )
            }
        }
    }
}

@Composable
fun FilaOpcionPerfil(opcion: OpcionPerfil, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icono dentro de un cuadrado redondeado
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(VerdePerfil.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = opcion.icono,
                contentDescription = opcion.titulo,
                tint = AzulPetroleo
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // TÃ­tulo y subtÃ­tulo
        Column(modifier = Modifier.weight(1f)) {
                Text(
                text = opcion.titulo,
                color = AzulNoche,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = opcion.subtitulo,
                color = Color.Gray,
                fontSize = 13.sp
            )
        }

        // Flecha a la derecha
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color.LightGray
        )
    }
}

@Composable
fun BotonCerrarSesion(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(52.dp),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.5.dp, RojoSalir),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = RojoSalir)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.Logout,
            contentDescription = null
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Cerrar sesion",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}