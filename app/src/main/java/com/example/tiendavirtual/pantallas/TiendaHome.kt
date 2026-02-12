package com.example.tiendavirtual.pantallas

import com.example.tiendavirtual.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable
fun TiendaHome(
    onVerDetalle: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Catálogo disponible:",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProductoItem(
            imagen = R.drawable.nike,
            nombre = "Zapatillas Nike",
            precio = "99.99 €",
            onVerClick = { onVerDetalle(0) }
        )
        ProductoItem(
            imagen = R.drawable.malaga,
            nombre = "Camiseta Malaga CF",
            precio = "69.9 €",
            onVerClick = { onVerDetalle(1) }
        )
        ProductoItem(
            imagen = R.drawable.gorramalaga,
            nombre = "Gorra Malaga CF",
            precio = "15.0 €",
            onVerClick = { onVerDetalle(2) }
        )
    }
}
@Composable
fun ProductoItem(
    imagen: Int,
    nombre: String,
    precio: String,
    onVerClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFEDEFF2)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = imagen),
                contentDescription = nombre,
                modifier = Modifier
                    .size(64.dp)
                    .padding(end = 12.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = nombre,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = precio,
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }

            Button(
                onClick = onVerClick,
                shape = RoundedCornerShape(50)
            ) {
                Text("Ver")
            }
        }
    }
}