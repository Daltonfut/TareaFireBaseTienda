package com.example.tiendavirtual.firebase

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun Registro(
    auth: FirebaseAuth,
    onRegistroOk: () -> Unit,
    onBack: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var muestraDialogRegistro by remember { mutableStateOf(false) }
    var passNotEquals by remember { mutableStateOf(false) }
    var errorFirebase by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Crear Cuenta", fontSize = 24.sp, modifier = Modifier.padding(bottom = 32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Repetir Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (email.isNotEmpty() && password.isNotEmpty() && password == confirmPassword) {
                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnSuccessListener {
                            muestraDialogRegistro = true
                        }
                        .addOnFailureListener { e ->
                            Log.e("Firebase", "Error en registro ${e.message}")
                            errorFirebase = e.message ?: "Error desconocido"
                        }
                } else if (password != confirmPassword) {
                    passNotEquals = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(text = "Regístrate", fontSize = 18.sp)
        }

        TextButton(onClick = onBack) {
            Text(text = "¿Ya tienes cuenta? Inicia sesión")
        }
    }
    if (muestraDialogRegistro) {
        AlertDialog(
            onDismissRequest = { },
            confirmButton = {
                TextButton(onClick = {
                    muestraDialogRegistro = false
                    onRegistroOk()
                }) {
                    Text("OK")
                }
            },
            title = { Text("¡Éxito!") },
            text = { Text("Cuenta creada correctamente.") }
        )
    }
    if (passNotEquals) {
        AlertDialog(
            onDismissRequest = { passNotEquals = false },
            confirmButton = {
                TextButton(onClick = { passNotEquals = false }) {
                    Text("Entendido")
                }
            },
            title = { Text("Error") },
            text = { Text("Las contraseñas no coinciden.") }
        )
    }
    if (errorFirebase.isNotEmpty()) {
        AlertDialog(
            onDismissRequest = { errorFirebase = "" },
            confirmButton = {
                TextButton(onClick = { errorFirebase = "" }) {
                    Text("OK")
                }
            },
            title = { Text("Error de Registro") },
            text = { Text(errorFirebase) }
        )
    }
}