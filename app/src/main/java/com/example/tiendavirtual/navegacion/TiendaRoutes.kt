package com.example.tiendavirtual.navegacion

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class TiendaRoutes : NavKey {
    @Serializable
    data object Login : TiendaRoutes()
    @Serializable
    data object Registro : TiendaRoutes()
    @Serializable
    data object Home : TiendaRoutes()
    @Serializable
    data class Details(val id: String) : TiendaRoutes()
    @Serializable
    data class Confirmacion(val id: String) : TiendaRoutes()
}