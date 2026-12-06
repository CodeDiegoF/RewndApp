package com.example.rewndapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rewndapp.model.Estado
import com.example.rewndapp.model.Serie
import com.example.rewndapp.ui.theme.Fondo
import com.example.rewndapp.ui.theme.FondoCaratula
import com.example.rewndapp.ui.theme.FondoTarjeta
import com.example.rewndapp.ui.theme.TextoSecundario

@Composable
fun PantallaPerfil(
    correo: String,
    fechaAlta: String,
    series: List<Serie>,
) {
    val usuario = correo.substringBefore("@")
    val viendo = series.count { it.estado == Estado.VIENDO }
    val porVer = series.count { it.estado == Estado.POR_VER }
    val completadas = series.count { it.estado == Estado.COMPLETADA }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(FondoCaratula),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = usuario.take(1).uppercase().ifEmpty { "?" },
                    color = Color.White,
                    fontSize = 24.sp
                )
            }
            Column {
                Text(
                    text = usuario,
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = correo,
                    color = TextoSecundario,
                    fontSize = 14.sp
                )
                if (fechaAlta.isNotBlank()) {
                    Text(
                        text = "Miembro desde $fechaAlta",
                        color = TextoSecundario,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(FondoTarjeta)
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Estadistica(numero = viendo, etiqueta = "Viendo")
            Estadistica(numero = porVer, etiqueta = "Por ver")
            Estadistica(numero = completadas, etiqueta = "Completadas")
        }

        Text(
            text = "Hablar de series sin spoilers",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        ItemInfo(
            icono = Icons.Default.Checklist,
            titulo = "Marca hasta dónde has visto",
            texto = "Si estás viendo la T4, ves comentarios de T1, T2 y T3. La T4 queda oculta hasta que la marques como terminada."
        )

        ItemInfo(
            icono = Icons.Default.ChatBubbleOutline,
            titulo = "Cada comentario se etiqueta por temporada",
            texto = "Cada comentario se etiqueta por temporada y evita spoilers de temporadas posteriores."
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(FondoTarjeta)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.VerifiedUser,
                contentDescription = null,
                tint = Color.White
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Avanza por temporadas",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Cuando termines una temporada, márcala como completada en «Editar». Puedes pulsar «Ver spoiler» para revelar un comentario sin cambiar tu progreso.",
                    color = TextoSecundario,
                    fontSize = 13.sp
                )
            }
        }

    }
}

@Composable
fun Estadistica(numero: Int, etiqueta: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "$numero",
            color = Color.White,
            fontSize = 24.sp
        )
        Text(
            text = etiqueta,
            color = TextoSecundario,
            fontSize = 12.sp
        )
    }
}

@Composable
fun ItemInfo(icono: ImageVector, titulo: String, texto: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(FondoTarjeta),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = Color.White
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = titulo,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = texto,
                color = TextoSecundario,
                fontSize = 13.sp
            )
        }
    }
}