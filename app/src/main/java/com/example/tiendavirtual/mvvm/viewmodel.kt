package com.example.tiendavirtual.mvvm

import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel : ViewModel() {
    private val db = Firebase.firestore
    private val productosCollection = db.collection("productos")

    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos

    init {
        escucharProductos()
    }

    private fun escucharProductos() {
        productosCollection.addSnapshotListener { snapshot, error ->
            if (error != null) return@addSnapshotListener
            if (snapshot != null) {
                val lista = snapshot.documents.mapNotNull {
                    val producto = it.toObject<Producto>()
                    producto?.id = it.id
                    producto
                }
                _productos.value = lista
            }
        }
    }

    fun getProducto(id: String): Producto? {
        return _productos.value.find { it.id == id }
    }

    fun insertar(nombre: String, precio: String, descripcion: String, url: String) {
        val nuevoProducto = Producto(
            nombre = nombre,
            precio = precio.toDoubleOrNull() ?: 0.0,
            Descripcion = descripcion,
            URL = url
        )
        productosCollection.add(nuevoProducto)
    }

    fun eliminar(id: String) {
        productosCollection.document(id).delete()
    }

    fun actualizar(id: String, nombre: String, precio: String, descripcion: String, url: String) {
        val productoActualizado = mapOf(
            "nombre" to nombre,
            "precio" to (precio.toDoubleOrNull() ?: 0.0),
            "Descripcion" to descripcion,
            "URL" to url
        )
        productosCollection.document(id).update(productoActualizado)
    }
}