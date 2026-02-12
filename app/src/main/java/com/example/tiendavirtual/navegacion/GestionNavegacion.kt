package com.example.tiendavirtual.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.tiendavirtual.firebase.Login
import com.example.tiendavirtual.firebase.Registro
import com.example.tiendavirtual.mvvm.HomeView
import com.example.tiendavirtual.mvvm.HomeViewModel
import com.example.tiendavirtual.pantallas.TiendaConfirmacion
import com.example.tiendavirtual.pantallas.TiendaDetails
import com.google.firebase.auth.FirebaseAuth

@Composable
fun GestionNavegacion(auth: FirebaseAuth) {
    val initialRoute = if (auth.currentUser != null) TiendaRoutes.Home else TiendaRoutes.Login
    val pilaNavegacion = remember { mutableStateListOf<TiendaRoutes>(initialRoute) }
    val homeViewModel: HomeViewModel = viewModel()

    NavDisplay(
        backStack = pilaNavegacion,
        onBack = {
            if (pilaNavegacion.size > 1) {
                pilaNavegacion.removeAt(pilaNavegacion.size - 1)
            }
        },
        entryProvider = { route: TiendaRoutes ->
            when (route) {
                is TiendaRoutes.Login -> NavEntry(route) {
                    Login(
                        auth = auth,
                        onLoginOk = {
                            pilaNavegacion.clear()
                            pilaNavegacion.add(TiendaRoutes.Home)
                        },
                        onRegistrerClick = {
                            pilaNavegacion.add(TiendaRoutes.Registro)
                        }
                    )
                }
                is TiendaRoutes.Registro -> NavEntry(route) {
                    Registro(
                        auth = auth,
                        onRegistroOk = {
                            pilaNavegacion.clear()
                            pilaNavegacion.add(TiendaRoutes.Home)
                        },
                        onBack = {
                            pilaNavegacion.removeAt(pilaNavegacion.size - 1)
                        }
                    )
                }
                is TiendaRoutes.Home -> NavEntry(route) {
                    HomeView(
                        viewModel = homeViewModel,
                        onVerProducto = { productoId ->
                            pilaNavegacion.add(TiendaRoutes.Details(productoId))
                        },
                        onLogout = {
                            pilaNavegacion.clear()
                            pilaNavegacion.add(TiendaRoutes.Login)
                        }
                    )
                }
                is TiendaRoutes.Details -> NavEntry(route) {
                    TiendaDetails(
                        id = route.id,

                        viewModel = homeViewModel,
                        onComprar = {
                            pilaNavegacion.add(TiendaRoutes.Confirmacion(route.id))
                        },
                        onVolver = {
                            if (pilaNavegacion.size > 1) {
                                pilaNavegacion.removeAt(pilaNavegacion.size - 1)
                            }
                        }
                    )
                }
                is TiendaRoutes.Confirmacion -> NavEntry(route) {
                    TiendaConfirmacion(
                        id = route.id,
                        onVolverHome = {
                            while (pilaNavegacion.size > 1) {
                                pilaNavegacion.removeAt(pilaNavegacion.size - 1)
                            }
                        }
                    )
                }
            }
        }
    )
}