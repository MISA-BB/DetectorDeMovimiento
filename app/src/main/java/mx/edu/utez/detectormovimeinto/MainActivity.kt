package mx.edu.utez.detectormovimeinto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import mx.edu.utez.detectormovimeinto.ui.screens.PantallaPrincipal
import mx.edu.utez.detectormovimeinto.ui.theme.DetectorMovimeintoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DetectorMovimeintoTheme {
                PantallaPrincipal()
            }
        }
    }
}
