package com.example.tiendavirtual.mvvm

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeView(
    viewModel: HomeViewModel,
    onVerProducto: (String) -> Unit,
    onLogout: () -> Unit
) {
    val productos by viewModel.productos.collectAsState()
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var idSeleccionado by remember { mutableStateOf<String?>(null) }

    val userEmail = FirebaseAuth.getInstance().currentUser?.email ?: "Usuario"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        // Cabecera: Bienvenida y Logout
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Bienvenido $userEmail",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            IconButton(onClick = { 
                FirebaseAuth.getInstance().signOut()
                onLogout()
            }) {
                Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Cerrar sesión")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Formulario de Producto
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            TextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFE5E7EB),
                    focusedContainerColor = Color(0xFFE5E7EB)
                )
            )
            TextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio") },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFE5E7EB),
                    focusedContainerColor = Color(0xFFE5E7EB)
                )
            )
            TextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFE5E7EB),
                    focusedContainerColor = Color(0xFFE5E7EB)
                )
            )
            TextField(
                value = url,
                onValueChange = { url = it },
                label = { Text("URL imagen") },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFE5E7EB),
                    focusedContainerColor = Color(0xFFE5E7EB)
                )
            )

            Button(
                onClick = {
                    if (nombre.isNotBlank() && precio.isNotBlank()) {
                        if (idSeleccionado == null) {
                            viewModel.insertar(nombre, precio, descripcion, url)
                        } else {
                            viewModel.actualizar(idSeleccionado!!, nombre, precio, descripcion, url)
                            idSeleccionado = null
                        }
                        nombre = ""
                        precio = ""
                        descripcion = ""
                        url = ""
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF536996))
            ) {
                Text(if (idSeleccionado == null) "Agregar Producto" else "Actualizar Producto")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista de Productos
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(productos) { producto ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE5E7EB))
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = producto.nombre,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = "${producto.precio} €",
                                fontSize = 14.sp,
                                color = Color.Gray
                            )
                        }
                        
                        Row {
                            IconButton(onClick = { 
                                producto.id?.let { onVerProducto(it) }
                            }) {
                                Icon(Icons.Default.Search, contentDescription = "Ver")
                            }
                            IconButton(onClick = {
                                nombre = producto.nombre
                                precio = producto.precio.toString()
                                descripcion = producto.Descripcion
                                url = producto.URL
                                idSeleccionado = producto.id
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Editar")
                            }
                            IconButton(onClick = {
                                producto.id?.let { viewModel.eliminar(it) }
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color(0xFFC0392B))
                            }
                        }
                    }
                }
            }
        }
    }
}