package mx.edu.utez.detectormovimeinto.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.utez.detectormovimeinto.sensors.rememberAcelerometro
import mx.edu.utez.detectormovimeinto.ui.components.ItemMovimiento
import mx.edu.utez.detectormovimeinto.ui.components.MedidorG
import mx.edu.utez.detectormovimeinto.ui.components.TarjetaSensibilidad
import mx.edu.utez.detectormovimeinto.ui.theme.Crema
import mx.edu.utez.detectormovimeinto.ui.theme.Dorado
import mx.edu.utez.detectormovimeinto.ui.theme.Rojo
import mx.edu.utez.detectormovimeinto.ui.theme.RojoOscuro
import mx.edu.utez.detectormovimeinto.viewmodel.MovimientoViewModel
import java.util.Locale

@Composable
fun PantallaPrincipal(vm: MovimientoViewModel = viewModel()) {
    val historial by vm.historial.collectAsState(initial = emptyList())
    val supera = vm.magnitud > vm.umbral

    // El sensor manda cada lectura al ViewModel
    rememberAcelerometro { x, y, z -> vm.onLectura(x, y, z) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(RojoOscuro, Rojo)))
            .statusBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "🎄 Detector de Movimiento 🎄",
            color = Dorado,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))
        MedidorG(fuerzaG = vm.fuerzaG, superaUmbral = supera)

        Spacer(Modifier.height(8.dp))
        Text(String.format(Locale.US, "%.1f m/s²", vm.magnitud), color = Crema)
        Text(
            if (supera) "¡Movimiento brusco!" else "Todo tranquilo",
            color = if (supera) Dorado else Crema,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))
        TarjetaSensibilidad(umbral = vm.umbral, onCambio = { vm.cambiarUmbral(it) })

        Spacer(Modifier.height(8.dp))
        Text(vm.mensaje, color = Crema)
        Spacer(Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { vm.simularGolpe() },
                colors = ButtonDefaults.buttonColors(containerColor = Dorado, contentColor = RojoOscuro)
            ) { Text("Simular golpe") }
            Button(
                onClick = { vm.limpiar() },
                colors = ButtonDefaults.buttonColors(containerColor = Dorado, contentColor = RojoOscuro)
            ) { Text("Limpiar") }
        }

        Spacer(Modifier.height(12.dp))
        Text(
            "Historial: ${historial.size}",
            color = Dorado,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth()
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(historial, key = { it.id }) { m -> ItemMovimiento(m) }
        }
    }
}
