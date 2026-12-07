package mx.edu.utez.detectormovimeinto.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.utez.detectormovimeinto.data.Movimiento
import mx.edu.utez.detectormovimeinto.ui.theme.Crema
import mx.edu.utez.detectormovimeinto.ui.theme.RojoOscuro
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ItemMovimiento(m: Movimiento) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Crema)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    String.format(Locale.US, "%.2f g", m.fuerzaG),
                    color = RojoOscuro,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    SimpleDateFormat("dd/MM HH:mm:ss", Locale.getDefault()).format(Date(m.fecha)),
                    color = RojoOscuro,
                    fontSize = 12.sp
                )
            }
            Text(
                if (m.enviado) "🎁 Enviado" else "⏳ Pendiente",
                color = RojoOscuro
            )
        }
    }
}
