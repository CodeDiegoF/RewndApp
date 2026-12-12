package com.example.rewndapp.routes

import androidx.navigation.NavDestination

object Rutas {
    const val AUTH = "auth"

    const val SPLASH = "inicio"
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR_CLAVE = "recuperar_clave"

    const val BIBLIOTECA = "biblioteca"
    const val DETALLE = "detalle/{id}"
    const val ANADIR = "anadir"
    const val ELIMINAR = "eliminar/{id}"
    const val EDITAR = "editar/{id}"
    const val PERFIL = "perfil"
    const val ESTRENOS = "estrenos"
    const val DETALLE_ESTRENO = "detalle_estreno/{id}"

    fun detalle(id: String) = "detalle/$id"
    fun eliminar(id: String) = "eliminar/$id"
    fun editar(id: String) = "editar/$id"
    fun detalleEstreno(id: String) = "detalle_estreno/$id"


    data class Seccion(val ruta: String, val nombre: String, val icono: Int)

    val secciones = listOf(
        Seccion(BIBLIOTECA, "Biblioteca", com.example.rewndapp.R.drawable.ic_biblioteca),
        Seccion(PERFIL, "Perfil", com.example.rewndapp.R.drawable.ic_perfil),
        Seccion(ESTRENOS, "Nuevos Estrenos", com.example.rewndapp.R.drawable.ic_estrenos)
    )

    fun NavDestination?.esSeccion(seccion: Seccion): Boolean =
        this?.route == seccion.ruta

    fun NavDestination?.esNivelSuperior(): Boolean =
        secciones.any { this.esSeccion(it) }

    // las utilizaré para poner la flecha de volver
    val RUTAS_DETALLE = listOf(DETALLE, ANADIR, EDITAR, ELIMINAR, DETALLE_ESTRENO)

}