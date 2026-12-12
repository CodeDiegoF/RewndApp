package com.example.rewndapp.ui.barras

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.rewndapp.R
import com.example.rewndapp.routes.Rutas
import com.example.rewndapp.ui.theme.FondoTarjeta
import com.example.rewndapp.ui.theme.Naranja
import com.example.rewndapp.ui.theme.TextoSecundario

@Composable
fun BarraInferior(
    seccionActual: String = Rutas.BIBLIOTECA,
    onBiblioteca: () -> Unit = {},
    onPerfil: () -> Unit = {},
    onEstrenos: () -> Unit = {}
) {
    NavigationBar(
        containerColor = FondoTarjeta,
        contentColor = Color.White,
        tonalElevation = 6.dp
    ) {
        NavigationBarItem(
            selected = seccionActual == Rutas.BIBLIOTECA,
            onClick = onBiblioteca,
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_biblioteca),
                    contentDescription = "Biblioteca"
                )
            },
            label = { Text("Biblioteca") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.Black,
                selectedTextColor = Color.White,
                indicatorColor = Naranja,
                unselectedIconColor = TextoSecundario,
                unselectedTextColor = TextoSecundario
            )
        )
        NavigationBarItem(
            selected = seccionActual == Rutas.ESTRENOS,
            onClick = onEstrenos,
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_estrenos),
                    contentDescription = "Nuevos estrenos"
                )
            },
            label = { Text("Estrenos") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.Black,
                selectedTextColor = Color.White,
                indicatorColor = Naranja,
                unselectedIconColor = TextoSecundario,
                unselectedTextColor = TextoSecundario
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_conversaciones),
                    contentDescription = "Conversaciones"
                )
            },
            label = { Text("Conversaciones") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.Black,
                selectedTextColor = Color.White,
                indicatorColor = Naranja,
                unselectedIconColor = TextoSecundario,
                unselectedTextColor = TextoSecundario
            )
        )
        NavigationBarItem(
            selected = seccionActual == Rutas.PERFIL,
            onClick = onPerfil,
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_perfil),
                    contentDescription = "Perfil"
                )
            },
            label = { Text("Perfil") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.Black,
                selectedTextColor = Color.White,
                indicatorColor = Naranja,
                unselectedIconColor = TextoSecundario,
                unselectedTextColor = TextoSecundario
            )
        )
    }
}