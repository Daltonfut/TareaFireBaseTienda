package com.example.tiendavirtual.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TiendaConfirmacion(
    id: String,
    onVolverHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Compra confirmada del producto $id", fontSize = 22.sp)

        Spacer(Modifier.height(16.dp))

        Button(onClick = onVolverHome) {
            Text("Volver a Home")
        }
    }
}