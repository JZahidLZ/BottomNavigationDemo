package com.example.bottomnavigationdemo.ui.pages.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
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

@Composable
fun HomePage(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFCCE3DE), // verde menta suave
                        Color(0xFFEAF4F4),
                        Color.White
                    )
                )
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        // 🌸 Saludo
        Text(
            text = "Bienvenida, Ana 🌿",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2C3A3A)
        )

        Text(
            text = "Relájate y disfruta tu día",
            fontSize = 18.sp,
            color = Color(0xFF4F5B5B),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // 🕯️ Banner con imagen
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(16.dp)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.spa_portada), // reemplaza por tu imagen en drawable
                contentDescription = "Spa Banner",
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // 💅 Accesos rápidos
        Text(
            text = "Accesos rápidos",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF2C3A3A),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            SpaOptionCard("Reservar cita", R.drawable.ic_add, Color(0xFF97C1A9))
            SpaOptionCard("Mis citas", R.drawable.ic_two, Color(0xFFB5D8CC))
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            SpaOptionCard("Servicios", R.drawable.ic_three, Color(0xFFADC4B0))
            SpaOptionCard("Perfil", R.drawable.profile, Color(0xFFD7E3E2))
        }
    }
}

@Composable
fun SpaOptionCard(title: String, icon: Int, background: Color) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(140.dp)
            .clickable { /* Navegar a la pantalla correspondiente */ },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = background),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = title,
                modifier = Modifier
                    .size(50.dp)
                    .padding(bottom = 10.dp)
            )
            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF2C3A3A)
            )
        }
    }
}

