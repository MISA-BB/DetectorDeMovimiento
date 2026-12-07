package mx.edu.utez.detectormovimeinto.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val EsquemaNavideno = darkColorScheme(
    primary = Rojo,
    onPrimary = Crema,
    secondary = Dorado,
    onSecondary = RojoOscuro,
    background = RojoOscuro,
    onBackground = Crema,
    surface = Crema,
    onSurface = RojoOscuro
)

@Composable
fun DetectorMovimeintoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaNavideno,
        typography = Typography,
        content = content
    )
}
