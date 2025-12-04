package com.example.bottomnavigationdemo.ui.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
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
fun RegistrationScreen(
    onRegisterSuccess: () -> Unit = {},
    onGoToLogin: () -> Unit = {}
) {

    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    var nameError by rememberSaveable { mutableStateOf<String?>(null) }
    var emailError by rememberSaveable { mutableStateOf<String?>(null) }
    var passwordError by rememberSaveable { mutableStateOf<String?>(null) }
    var confirmPasswordError by rememberSaveable { mutableStateOf<String?>(null) }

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
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        /** 🔹 Flecha regresar */
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { onGoToLogin() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Regresar",
                    tint = Color(0xFF2C3A3A)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        /** 🔹 Título */
        Text(
            text = "Registro",
            fontSize = 32.sp,
            color = Color(0xFF2C3A3A),
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Crea tu cuenta para continuar",
            fontSize = 18.sp,
            color = Color(0xFF4F5B5B)
        )

        Spacer(modifier = Modifier.height(24.dp))

        /** ✅ VALIDACIÓN NOMBRE */
        Input(
            value = name,
            onValueChange = {
                name = it
                nameError = null
            },
            placeholder = "Nombre",
            isError = nameError != null,
            errorMessage = nameError
        )

        /** ✅ VALIDACIÓN CORREO */
        Input(
            value = email,
            onValueChange = {
                email = it
                emailError = null
            },
            placeholder = "Correo",
            isError = emailError != null,
            errorMessage = emailError
        )

        /** ✅ VALIDACIÓN CONTRASEÑA */
        Input(
            value = password,
            onValueChange = {
                password = it
                passwordError = null
            },
            placeholder = "Contraseña",
            visualTransformation = PasswordVisualTransformation(),
            isError = passwordError != null,
            errorMessage = passwordError
        )

        /** ✅ VALIDACIÓN CONFIRMAR CONTRASEÑA */
        Input(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
                confirmPasswordError = null
            },
            placeholder = "Confirmar contraseña",
            visualTransformation = PasswordVisualTransformation(),
            isError = confirmPasswordError != null,
            errorMessage = confirmPasswordError
        )

        Spacer(modifier = Modifier.height(24.dp))

        /** 🔹 Botón registrar */
        Button(
            onClick = {

                /** ✅ Reglas de validación */

                // NOMBRE
                when {
                    name.isEmpty() ->
                        nameError = "El nombre es requerido"

                    !name.matches(Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$")) ->
                        nameError = "El nombre no puede contener números ni símbolos"

                    name.length < 3 ->
                        nameError = "El nombre debe tener mínimo 3 letras"
                }

                // CORREO
                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    emailError = "Correo inválido"
                }

                // CONTRASEÑA
                when {
                    password.length < 8 ->
                        passwordError = "Debe tener al menos 8 caracteres"

                    password.contains(" ") ->
                        passwordError = "La contraseña no puede contener espacios"
                }

                // CONFIRMAR
                if (confirmPassword != password) {
                    confirmPasswordError = "Las contraseñas no coinciden"
                }

                /** ✅ Si todo es válido, sigue */
                if (
                    nameError == null &&
                    emailError == null &&
                    passwordError == null &&
                    confirmPasswordError == null
                ) {
                    onRegisterSuccess()
                }

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF97C1A9)
            ),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(
                text = "Registrarse",
                color = Color.White,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = { onGoToLogin() }) {
            Text(
                "¿Ya tienes cuenta? Inicia sesión",
                color = Color(0xFF2C3A3A),
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationPreview() {
    MaterialTheme {
        RegistrationScreen()
    }
}
