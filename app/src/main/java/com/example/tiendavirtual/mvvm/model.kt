package com.example.tiendavirtual.mvvm

import com.google.firebase.firestore.PropertyName

data class Producto(
    var id: String? = null,
    val nombre: String = "",
    val precio: Double = 0.0,
    @get:PropertyName("Descripcion") @set:PropertyName("Descripcion") var Descripcion: String = "",
    @get:PropertyName("URL") @set:PropertyName("URL") var URL: String = ""
)