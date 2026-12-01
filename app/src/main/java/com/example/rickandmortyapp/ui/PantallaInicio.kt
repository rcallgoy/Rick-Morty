package com.example.rickandmortyapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/// COLORES DE LA PANTALLA DE INICIO
private val VerdePortal = Color(0xFF97CE4C)
private val VerdeOscuro = Color(0xFF2B6E1F)
private val AzulRick = Color(0xFF00B5CC)

/// PANTALLA DE INICIO (vista sin estado: recibe los textos y emite el click)
@Composable
fun PantallaInicio(
    titulo: String = "Rick\nand Morty",
    subtitulo: String = "Viaja entre dimensiones",
    textoBoton: String = "Comenzar",
    onComenzarClick: () -> Unit = {}
) {
    // Box nos permite apilar capas: imagen -> degradado -> contenido
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // 1. Imagen de fondo que ocupa toda la pantalla
        Image(
            painter = painterResource(id = R.drawable.fondo_portal),
            contentDescription = "Fondo de portal",
            modifier = Modifier.fillMaxSize(),
            // Recorta la imagen para que rellene sin deformarse
            contentScale = ContentScale.Crop
        )

        // 2. Degradado oscuro para que el texto y el botón se lean bien
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.55f),
                            Color.Transparent,
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.85f)
                        )
                    )
                )
        )

        // 3. Contenido: título arriba y botón abajo en el centro
        Column(
            modifier = Modifier
                .fillMaxSize()
                // Evita que se solape con la barra de estado / navegación
                .systemBarsPadding()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Título principal
            TituloRickAndMorty(titulo = titulo, subtitulo = subtitulo)

            // Botón "Comenzar"
            BotonComenzar(texto = textoBoton, onClick = onComenzarClick)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantallaInicio() {
    PantallaInicio()
}

@Composable
fun TituloRickAndMorty(titulo: String, subtitulo: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // "Rick and Morty" en verde con sombra azul, estilo de la serie
        Text(
            text = titulo,
            textAlign = TextAlign.Center,
            style = TextStyle(
                color = VerdePortal,
                fontSize = 56.sp,
                lineHeight = 58.sp,
                fontWeight = FontWeight.Black,
                shadow = Shadow(
                    color = AzulRick,
                    offset = Offset(6f, 6f),
                    blurRadius = 12f
                )
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Subtítulo pequeño
        Text(
            text = subtitulo,
            color = Color.White.copy(alpha = 0.85f),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 2.sp
        )
    }
}

@Composable
fun BotonComenzar(texto: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth(0.7f)
            .height(56.dp),
        // Bordes muy redondeados (forma de píldora)
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = VerdePortal,
            contentColor = VerdeOscuro
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
    ) {
        Text(
            text = texto,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
