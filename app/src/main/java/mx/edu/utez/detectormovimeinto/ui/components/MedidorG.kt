package mx.edu.utez.detectormovimeinto.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.utez.detectormovimeinto.ui.theme.Crema
import mx.edu.utez.detectormovimeinto.ui.theme.Dorado
import java.util.Locale

@Composable
fun MedidorG(fuerzaG: Float, superaUmbral: Boolean) {
    Box(
        modifier = Modifier
            .size(200.dp)
            .border(6.dp, if (superaUmbral) Crema else Dorado, CircleShape)
            .background(
                if (superaUmbral) Dorado.copy(alpha = 0.35f) else Color(0x33000000),
                CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                String.format(Locale.US, "%.2f", fuerzaG),
                color = Crema,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold
            )
            Text("fuerza g", color = Dorado, fontSize = 18.sp)
        }
    }
}
