package com.example.rewndapp.ui.barras

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.rewndapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(
    onAbrirMenu: () -> Unit,
    onBibioteca: () -> Unit,
    onPerfil: () -> Unit,
    onEstrenos: () -> Unit,
    onCerrarSesion: () -> Unit,
    titulo: String,
    onAtras: () -> Unit,
    esNivelSuperior: Boolean,
    esBiblioteca: Boolean
) {
    var menuAbierto by remember { mutableStateOf(false) }

    TopAppBar(
        title = {
            if (esBiblioteca) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Rewnd |",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = "Mi Biblioteca",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(4.dp)
                    )
                }
            } else {
                Text(titulo)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onBackground,
            navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
            actionIconContentColor = MaterialTheme.colorScheme.primary
        ),
        navigationIcon = {
            if (esNivelSuperior) {
                IconButton(onClick = onAbrirMenu) {
                    Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                }
            } else {
                IconButton(onClick = onAtras) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            }
        },
        actions = {

            if (!esBiblioteca) {
                IconButton(onClick = onBibioteca) {
                    Icon(Icons.Default.Home, contentDescription = "Inicio")
                }
            }

            if (esNivelSuperior) {
                Box {
                    IconButton(onClick = { menuAbierto = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Más opciones")
                    }
                    DropdownMenu(
                        expanded = menuAbierto,
                        onDismissRequest = { menuAbierto = false }
                    ) {
                        DropdownMenuItem(
                        text = { Text("Nuevos estrenos") },
                        leadingIcon = {
                            Icon(painterResource(id = R.drawable.ic_estrenos), contentDescription = null)
                        },
                        onClick = {
                            menuAbierto = false
                            onEstrenos()
                        }
                    )
                        DropdownMenuItem(
                            text = { Text("Mi perfil") },
                            leadingIcon = {
                                Icon(painterResource(id = R.drawable.ic_perfil), contentDescription = null)
                            },
                            onClick = {
                                menuAbierto = false
                                onPerfil()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Cerrar sesión") },
                            leadingIcon = {
                                Icon(painterResource(id = R.drawable.ic_logout), contentDescription = null)
                            },
                            onClick = {
                                menuAbierto = false
                                onCerrarSesion()
                            }
                        )
                    }
                }
            }
        }
    )
}