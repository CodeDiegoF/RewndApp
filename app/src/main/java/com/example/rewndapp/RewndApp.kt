package com.example.rewndapp

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rewndapp.repositories.AuthRepository
import com.example.rewndapp.repositories.SerieRepository
import com.example.rewndapp.routes.Rutas
import com.example.rewndapp.routes.Rutas.ANADIR
import com.example.rewndapp.routes.Rutas.DETALLE
import com.example.rewndapp.routes.Rutas.EDITAR
import com.example.rewndapp.routes.Rutas.ELIMINAR
import com.example.rewndapp.routes.Rutas.ESTRENOS
import com.example.rewndapp.routes.Rutas.PERFIL
import com.example.rewndapp.routes.Rutas.esNivelSuperior
import com.example.rewndapp.routes.Rutas.secciones
import com.example.rewndapp.ui.barras.BarraInferior
import com.example.rewndapp.ui.barras.BarraSuperior
import com.example.rewndapp.ui.screens.PantallaAdicion
import com.example.rewndapp.ui.screens.PantallaBiblioteca
import com.example.rewndapp.ui.screens.PantallaBorrado
import com.example.rewndapp.ui.screens.PantallaDetalle
import com.example.rewndapp.ui.screens.PantallaDetalleEstreno
import com.example.rewndapp.ui.screens.PantallaEdicion
import com.example.rewndapp.ui.screens.PantallaEstrenos
import com.example.rewndapp.ui.screens.PantallaLogin
import com.example.rewndapp.ui.screens.PantallaRecuperar
import com.example.rewndapp.ui.screens.PantallaRegistro
import com.example.rewndapp.ui.screens.PantallaSplash
import com.example.rewndapp.ui.screens.PantallaPerfil
import com.example.rewndapp.viewmodel.AuthViewModel
import com.example.rewndapp.viewmodel.SeriesViewModel
import kotlinx.coroutines.launch

@Composable
fun RewndApp(
    viewModel: SeriesViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel()
) {
    val navController = rememberNavController()

    val uiState = viewModel.uiState
    val authUiState = authViewModel.uiState

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val entrada by navController.currentBackStackEntryAsState()
    val rutaActual = entrada?.destination?.route
    val rutaDetalle = rutaActual in Rutas.RUTAS_DETALLE
    val seccionActual = when (rutaActual) {
        Rutas.PERFIL -> Rutas.PERFIL
        Rutas.ESTRENOS, Rutas.DETALLE_ESTRENO -> Rutas.ESTRENOS
        else -> Rutas.BIBLIOTECA
    }
    val correo = AuthRepository.correo()

    val destino = entrada?.destination
    val esNivelSuperior = destino.esNivelSuperior()

    val mostrarBarras = esNivelSuperior || rutaDetalle

    fun titulo(ruta: String?): String {
        return when (ruta) {
            DETALLE -> "Detalle de la serie"
            ANADIR -> "Añadir serie"
            EDITAR -> "Editar progreso"
            ELIMINAR -> "Eliminar serie"
            PERFIL -> "Mi perfil"
            ESTRENOS -> "Nuevos estrenos"
            else -> "Rewnd"
        }
    }

    LaunchedEffect(authUiState.haySesion) {
        val ruta = navController.currentDestination?.route
        if (authUiState.haySesion) {
            if (ruta == Rutas.LOGIN || ruta == Rutas.REGISTRO) {
                navController.navigate(Rutas.BIBLIOTECA) {
                    popUpTo(navController.graph.id) { inclusive = true }
                }
            }
        } else {
            if (ruta != null && ruta != Rutas.SPLASH && ruta != Rutas.LOGIN
                && ruta != Rutas.REGISTRO && ruta != Rutas.RECUPERAR_CLAVE
            ) {
                navController.navigate(Rutas.LOGIN) {
                    popUpTo(navController.graph.id) { inclusive = true }
                }
            }
        }
    }

    fun irASeccion(ruta: String) {
        navController.navigate(ruta) {
            popUpTo(Rutas.BIBLIOTECA)
            launchSingleTop = true
        }
    }

    val coloresItem = NavigationDrawerItemDefaults.colors(
        selectedContainerColor = MaterialTheme.colorScheme.primary,
        selectedTextColor = MaterialTheme.colorScheme.onPrimary,
        selectedIconColor = MaterialTheme.colorScheme.onPrimary
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = esNivelSuperior,
        drawerContent = {
            ModalDrawerSheet(drawerContainerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Rewnd",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = correo,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                secciones.forEach { seccion ->
                    NavigationDrawerItem(
                        label = { Text(seccion.nombre) },
                        icon = {
                            Icon(
                                painterResource(id = seccion.icono),
                                contentDescription = null
                            )
                        },
                        selected = seccion.ruta == seccionActual,
                        colors = coloresItem,
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                        onClick = {
                            scope.launch { drawerState.close() }
                            irASeccion(seccion.ruta)
                        }
                    )
                }
                NavigationDrawerItem(
                    label = { Text("Cerrar sesión") },
                    icon = {
                        Icon(
                            painterResource(id = R.drawable.ic_logout),
                            contentDescription = null
                        )
                    },
                    selected = false,
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                    onClick = {
                        scope.launch { drawerState.close() }
                        authViewModel.onCerrarSesion()
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                if(mostrarBarras){
                    BarraSuperior(
                        onAbrirMenu = { scope.launch { drawerState.open() } },
                        onBibioteca = { irASeccion(Rutas.BIBLIOTECA) },
                        onPerfil = { irASeccion(PERFIL) },
                        onEstrenos = { irASeccion(ESTRENOS) },
                        onCerrarSesion = { authViewModel.onCerrarSesion() },
                        titulo = titulo(rutaActual),
                        onAtras = { navController.popBackStack() },
                        esNivelSuperior = esNivelSuperior,
                        esBiblioteca = rutaActual == Rutas.BIBLIOTECA
                    )
                }
            },
            bottomBar = {
                if(mostrarBarras){
                    BarraInferior(
                        seccionActual = seccionActual,
                        onBiblioteca = { irASeccion(Rutas.BIBLIOTECA) },
                        onPerfil = { irASeccion(Rutas.PERFIL) },
                        onEstrenos = { irASeccion(Rutas.ESTRENOS) }
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Rutas.SPLASH,
                modifier = Modifier.padding(innerPadding),

                enterTransition = {
                    slideIntoContainer(
                        AnimatedContentTransitionScope.SlideDirection.Start,
                        tween(300)
                    )
                },
                exitTransition = {
                    slideOutOfContainer(
                        AnimatedContentTransitionScope.SlideDirection.Start,
                        tween(300)
                    )
                },

                popEnterTransition = {
                    slideIntoContainer(
                        AnimatedContentTransitionScope.SlideDirection.End,
                        tween(300)
                    )
                },
                popExitTransition = {
                    slideOutOfContainer(
                        AnimatedContentTransitionScope.SlideDirection.End,
                        tween(300)
                    )
                }
            ) {
                composable(Rutas.SPLASH) {
                    PantallaSplash {
                        if (authUiState.haySesion) {
                            navController.navigate(Rutas.BIBLIOTECA) {
                                popUpTo(Rutas.SPLASH) { inclusive = true }
                            }
                        } else {
                            navController.navigate(Rutas.LOGIN) {
                                popUpTo(Rutas.SPLASH) { inclusive = true }
                            }
                        }
                    }
                }

                composable(Rutas.REGISTRO) {
                    PantallaRegistro(
                        cargando = authUiState.cargando,
                        error = authUiState.error,
                        onRegistro = { email, contrasenia, repetir ->
                            authViewModel.onRegistro(email, contrasenia, repetir)
                        },
                        onIrALogin = { navController.popBackStack() },
                        onLimpiarError = { authViewModel.onLimpiarError() }
                    )
                }

                composable(Rutas.LOGIN) {
                    PantallaLogin(
                        cargando = authUiState.cargando,
                        error = authUiState.error,
                        onLogin = { email, contrasenia ->
                            authViewModel.onLogin(email, contrasenia)
                        },
                        onIrARegistro = { navController.navigate(Rutas.REGISTRO) },
                        onIrARecuperar = { navController.navigate(Rutas.RECUPERAR_CLAVE) },
                        onLimpiarError = { authViewModel.onLimpiarError() }
                    )
                }

                composable(Rutas.RECUPERAR_CLAVE) {
                    PantallaRecuperar(
                        cargando = authUiState.cargando,
                        error = authUiState.error,
                        mensaje = authUiState.mensaje,
                        onRecuperar = { email -> authViewModel.onRecuperarClave(email) },
                        onIrALogin = { navController.popBackStack() },
                        onLimpiarError = { authViewModel.onLimpiarError() }
                    )
                }

                composable (Rutas.PERFIL){
                    PantallaPerfil(
                        correo = correo,
                        fechaAlta = AuthRepository.fechaAlta(),
                        series = uiState.seriesList
                    )
                }

                composable(Rutas.BIBLIOTECA) {
                    PantallaBiblioteca(
                        textoFiltro = uiState.textoFiltro,
                        resultados = uiState.resultados,
                        onBuscar = { texto -> viewModel.onFiltrarTexto(texto) },
                        series = uiState.seriesFiltradas,
                        onSerieClick = { serie -> navController.navigate(Rutas.detalle(serie.id)) },
                        onAnadir = { navController.navigate(Rutas.ANADIR) },
                        onFiltrar = { estado -> viewModel.onFiltrarSeries(estado) },
                        filtroEstado = uiState.estadoSerie,
                        correo = correo
                    )
                }

                composable(
                    route = Rutas.DETALLE,
                    arguments = listOf(navArgument("id") { type = NavType.StringType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")
                    val serie = uiState.seriesList.find { it.id == id }
                    if (serie != null) {
                        PantallaDetalle(
                            serie = serie,
                            onVolver = { navController.popBackStack() },
                            onEliminar = { navController.navigate(Rutas.eliminar(serie.id)) },
                            onEditar = {
                                viewModel.onLimpiarError()
                                navController.navigate(Rutas.editar(serie.id))
                            }
                        )
                    }
                }

                composable(Rutas.ANADIR) {
                    PantallaAdicion(
                        serieEncontrada = uiState.serieEncontrada,
                        textoBusqueda = uiState.textoBusqueda,
                        resultados = uiState.resultados,
                        onBuscar = { texto -> viewModel.onBusqueda(texto) },
                        onSeleccionar = { serie -> viewModel.onResultadoClick(serie) },
                        onAnadir = {
                            if (uiState.serieEncontrada != null) {
                                viewModel.onConfirmarAnadir()
                                navController.popBackStack()
                            }
                        },
                        onVolver = { navController.popBackStack() }
                    )
                }

                composable(
                    route = Rutas.ELIMINAR,
                    arguments = listOf(navArgument("id") { type = NavType.StringType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")
                    val serie = uiState.seriesList.find { it.id == id }
                    if (serie != null) {
                        PantallaBorrado(
                            serie = serie,
                            onConfirmar = {
                                viewModel.onConfirmarBorrado(serie.id)
                                navController.popBackStack(
                                    route = Rutas.BIBLIOTECA,
                                    inclusive = false
                                )
                            },
                            onCancelar = { navController.popBackStack() }
                        )
                    }
                }

                composable(
                    route = Rutas.EDITAR,
                    arguments = listOf(navArgument("id") { type = NavType.StringType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")
                    val serie = uiState.seriesList.find { it.id == id }
                    if (serie != null) {
                        PantallaEdicion(
                            serie = serie,
                            error = uiState.errorEdicion,
                            onVolver = { navController.popBackStack() },
                            onGuardar = { estado, temporada, terminada ->
                                val guardado =
                                    viewModel.onGuardarEdicion(
                                        estado,
                                        temporada,
                                        terminada,
                                        serie.id
                                    )
                                if (guardado) {
                                    navController.popBackStack()
                                }
                            },
                            onLimpiarError = { viewModel.onLimpiarError() }
                        )
                    }
                }

                composable(Rutas.ESTRENOS) {
                    PantallaEstrenos(
                        estrenos = SerieRepository.getEstrenos(),
                        onSerieClick = { serie -> navController.navigate(Rutas.detalleEstreno(serie.id)) }
                    )
                }

                composable(
                    route = Rutas.DETALLE_ESTRENO,
                    arguments = listOf(navArgument("id") { type = NavType.StringType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")
                    val serie = SerieRepository.getEstrenos().find { it.id == id }
                    if (serie != null) {
                        PantallaDetalleEstreno(
                            serie = serie,
                            onVolver = { navController.popBackStack() },
                            yaEnBiblioteca = uiState.seriesList.any { it.titulo == serie.titulo },
                            onAnadir = { viewModel.onAnadirEstreno(serie) }
                        )
                    }
                }
            }
        }
        BackHandler(enabled = drawerState.isOpen) {
            scope.launch { drawerState.close() }
        }
    }
}