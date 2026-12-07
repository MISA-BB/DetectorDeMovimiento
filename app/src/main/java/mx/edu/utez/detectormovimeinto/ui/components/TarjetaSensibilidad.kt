package mx.edu.utez.detectormovimeinto.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import mx.edu.utez.detectormovimeinto.ui.theme.Crema
import mx.edu.utez.detectormovimeinto.ui.theme.Rojo
import mx.edu.utez.detectormovimeinto.ui.theme.RojoOscuro
import java.util.Locale

@Composable
fun TarjetaSensibilidad(umbral: Float, onCambio: (Float) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Crema)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(
                String.format(Locale.US, "Sensibilidad: %.1f m/s²", umbral),
                color = RojoOscuro,
                fontWeight = FontWeight.SemiBold
            )
            Slider(
                value = umbral,
                onValueChange = onCambio,
                valueRange = 11f..40f,
                colors = SliderDefaults.colors(
                    thumbColor = Rojo,
                    activeTrackColor = Rojo
                )
            )
        }
    }
}
