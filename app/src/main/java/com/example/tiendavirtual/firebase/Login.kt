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
fun Login(
    auth: FirebaseAuth,
    onLoginOk: () -> Unit,
    onRegistrerClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var muestraDialogError by remember { mutableStateOf(false) }
    var mensajeError by remember { mutableStateOf("Email o contraseña incorrectos.") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Iniciar Sesión", fontSize = 24.sp, modifier = Modifier.padding(bottom = 32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                val emailTrim = email.trim()
                if (emailTrim.isNotEmpty() && password.isNotEmpty()) {
                    auth.signInWithEmailAndPassword(emailTrim, password)
                        .addOnSuccessListener {
                            onLoginOk()
                        }
                        .addOnFailureListener { e ->
                            Log.e("Firebase", "Error en login ${e.message}")
                            mensajeError = e.localizedMessage ?: "Error al iniciar sesión"
                            muestraDialogError = true
                        }
                } else {
                    mensajeError = "Por favor, rellena todos los campos."
                    muestraDialogError = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(text = "Entrar", fontSize = 18.sp)
        }

        TextButton(onClick = onRegistrerClick) {
            Text(text = "¿No tienes cuenta? Regístrate")
        }
    }

    if (muestraDialogError) {
        AlertDialog(
            onDismissRequest = { muestraDialogError = false },
            confirmButton = {
                TextButton(onClick = { muestraDialogError = false }) {
                    Text("OK")
                }
            },
            title = { Text("Error") },
            text = { Text(mensajeError) }
        )
    }
}