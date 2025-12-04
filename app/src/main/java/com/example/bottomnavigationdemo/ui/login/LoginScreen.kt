package com.example.bottomnavigationdemo.ui.login

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bottomnavigationdemo.ui.components.Input

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit = {},
    onGoToRegister: () -> Unit = {}
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFCCE3DE),
                        Color(0xFFEAF4F4),
                        Color.White
                    )
                )
            )
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        /** 🔹 Título */
        Text(
            text = "Iniciar sesión",
            color = Color(0xFF2C3A3A),
            fontSize = 32.sp,
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Bienvenida de nuevo",
            color = Color(0xFF4F5B5B),
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        /** 🔹 Correo */
        Input(
            value = email,
            onValueChange = {
                email = it
                emailError = false
            },
            placeholder = "Correo electrónico",
            isError = emailError,
            errorMessage = if (emailError) "El correo es inválido" else null
        )

        Spacer(modifier = Modifier.height(12.dp))

        /** 🔹 Contraseña */
        Input(
            value = password,
            onValueChange = {
                password = it
                passwordError = false
            },
            placeholder = "Contraseña",
            visualTransformation = PasswordVisualTransformation(),
            isError = passwordError,
            errorMessage = if (passwordError) "La contraseña debe tener al menos 8 caracteres" else null
        )

        Spacer(modifier = Modifier.height(28.dp))

        /** 🔹 Botón iniciar sesión */
        Button(
            onClick = {
                emailError = !Patterns.EMAIL_ADDRESS.matcher(email).matches()

                // ✅ Validación de mínimo 8 caracteres
                passwordError = password.length < 8

                if (!emailError && !passwordError) {
                    onLoginSuccess()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF97C1A9)
            )
        ) {
            Text(
                text = "Iniciar sesión",
                color = Color.White,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        /** 🔹 Enlace registrar */
        Row(
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                "¿No tienes cuenta? ",
                color = Color(0xFF4F5B5B)
            )

            Text(
                text = "Regístrate",
                color = Color(0xFF2C3A3A),
                modifier = Modifier.clickable { onGoToRegister() },
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    MaterialTheme {
        LoginScreen()
    }
}
