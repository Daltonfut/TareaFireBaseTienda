package com.example.tiendavirtual.firebase

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tiendavirtual.mvvm.HomeViewModel
import com.example.tiendavirtual.mvvm.Producto

@Composable
fun PantHome(viewModel: HomeViewModel = viewModel()) {
    val productos by viewModel.productos.collectAsState()
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre Producto") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    viewModel.insertar(nombre, precio, "", "")
                    nombre = ""
                    precio = ""
                }
            ) {
                Text("Agregar producto")
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(productos) { prod ->
                    ProductoCard(producto = prod)
                }
            }
        }
    }
}
@Composable
fun ProductoCard(producto: Producto) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Producto: ${producto.nombre}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Precio: ${producto.precio} €", style = MaterialTheme.typography.bodyMedium)
        }
    }
}