package com.example.bottomnavigationdemo.ui.pages.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bottomnavigationdemo.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilePage(modifier: Modifier = Modifier) {

    Scaffold { innerPadding ->

        Column(
            modifier = modifier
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
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            // Portada
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(10.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.spaportada),
                    contentDescription = "Portada",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            // Foto de perfil
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.spaprofile),
                    contentDescription = "Foto de perfil",
                    modifier = Modifier
                        .offset(y = (-50).dp)
                        .size(120.dp)
                        .clip(CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // CARD principal
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Nombre
                    Text(
                        text = "Vital Spa",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2C3A3A)
                    )

                    // Correo
                    Text(
                        text = "vitalspa@gmail.com",
                        fontSize = 16.sp,
                        color = Color(0xFF4F5B5B)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Botón editar
                    Button(
                        onClick = { /* Editar perfil */ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF97C1A9)
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.height(45.dp)
                    ) {
                        Text("Editar perfil", color = Color.White)
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    // Info
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ProfileInfoRow("📞 Teléfono", "+52 555 123 4567")
                        ProfileInfoRow("💳 Membresía", "Premium")
                        ProfileInfoRow("🌸 Puntos acumulados", "120")
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Divider(color = Color(0xFFE0E0E0))

                    Spacer(modifier = Modifier.height(16.dp))

                    // Historial
                    Text(
                        text = "Historial de servicios",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2C3A3A),
                        fontSize = 18.sp,
                        modifier = Modifier.align(Alignment.Start)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    val historial = listOf(
                        "Masaje relajante - 10 Oct 2025",
                        "Facial hidratante - 25 Sep 2025",
                        "Manicure spa - 12 Ago 2025"
                    )

                    historial.forEach { servicio ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F7F4)),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Text(
                                text = servicio,
                                modifier = Modifier.padding(14.dp),
                                color = Color(0xFF2C3A3A),
                                fontSize = 15.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Botón cerrar sesión
                    Button(
                        onClick = { /* Cerrar sesión */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB85141)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Cerrar sesión", color = Color.White, fontSize = 16.sp)
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun ProfileInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 15.sp, color = Color(0xFF2C3A3A))
        Text(value, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF2C3A3A))
    }
}
