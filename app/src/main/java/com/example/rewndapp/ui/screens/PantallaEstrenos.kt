package com.example.rewndapp.ui.screens


import android.R.attr.bottom
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rewndapp.model.Serie
import com.example.rewndapp.repositories.SerieRepository
import com.example.rewndapp.ui.theme.Fondo


@Composable
fun PantallaEstrenos(
    estrenos: List<Serie>,
    onSerieClick: (Serie) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Fondo)
            .padding(16.dp)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                // ItemInfo se encuentra en la pantalla de perfil
                ItemInfo(
                    icono = Icons.Default.WarningAmber,
                    titulo = "Lista NO modificable solo de consulta",
                    texto = "¿Te has perdido algo? Descubre aquí los nuevos estrenos de este año, si te gusta puedes añadirlo a tu biblioteca desde su pantalla de detalle"
                )
            }

            items(estrenos) { serie ->
                TarjetaSerie(
                    serie = serie,
                    onClick = { onSerieClick(serie) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EstrenosPreview() {
    MaterialTheme {
        PantallaEstrenos(
            estrenos = SerieRepository.getEstrenos(),
            onSerieClick = {  }
        )
    }
}