package com.example.bottomnavigationdemo.ui.pages.notification

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
fun NotificationPage(modifier: Modifier = Modifier) {

    val notifications = listOf(
        NotificationItem("Tu cita ha sido confirmada", "Gracias por reservar con nosotros", R.drawable.ic_one),
        NotificationItem("Promoción del día", "20% de descuento en masajes relajantes", R.drawable.ic_two),
        NotificationItem("Recordatorio", "Tu próxima cita es mañana a las 4:00 PM", R.drawable.ic_three)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFEAF4F4),
                        Color(0xFFCCE3DE),
                        Color.White
                    )
                )
            )
            .padding(16.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // ✅ Título
        Text(
            text = "Notificaciones",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2C3A3A)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ✅ Lista de notificaciones
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(notifications) { item ->
                NotificationCard(item)
            }
        }
    }
}

data class NotificationItem(
    val title: String,
    val message: String,
    val icon: Int
)

@Composable
fun NotificationCard(item: NotificationItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ✅ Icono circular
            Image(
                painter = painterResource(id = item.icon),
                contentDescription = item.title,
                modifier = Modifier
                    .size(55.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            // ✅ Texto
            Column {
                Text(
                    text = item.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2C3A3A)
                )
                Text(
                    text = item.message,
                    fontSize = 14.sp,
                    color = Color(0xFF4F5B5B)
                )
            }
        }
    }
}
