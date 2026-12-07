package mx.edu.utez.detectormovimeinto.viewmodel

import android.app.Application
import android.hardware.SensorManager
import android.os.SystemClock
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mx.edu.utez.detectormovimeinto.data.AppDatabase
import mx.edu.utez.detectormovimeinto.data.Movimiento
import mx.edu.utez.detectormovimeinto.network.MovimientoRequest
import mx.edu.utez.detectormovimeinto.network.RetrofitClient
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.math.sqrt

class MovimientoViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.obtener(app).movimientoDao()

    val historial = dao.obtenerTodos()

    var fuerzaG by mutableStateOf(0f)
        private set
    var magnitud by mutableStateOf(0f)
        private set
    var umbral by mutableStateOf(15f) // en m/s²
        private set
    var mensaje by mutableStateOf("Sacude el teléfono 🎁")
        private set

    private var ultimoRegistro = 0L

    // Fórmula del profe: raíz de (x² + y² + z²), luego se divide entre 9.81 para tener g
    fun onLectura(x: Float, y: Float, z: Float) {
        magnitud = sqrt(x * x + y * y + z * z)
        fuerzaG = magnitud / SensorManager.GRAVITY_EARTH

        val ahora = SystemClock.elapsedRealtime()
        if (magnitud > umbral && ahora - ultimoRegistro > 2000) {
            ultimoRegistro = ahora
            registrar(fuerzaG)
        }
    }

    fun cambiarUmbral(nuevo: Float) {
        umbral = nuevo
    }

    fun simularGolpe() = registrar(3f)

    fun limpiar() {
        viewModelScope.launch { dao.borrarTodo() }
    }

    // Corrutina: guarda en Room y manda el POST con Retrofit
    private fun registrar(g: Float) {
        viewModelScope.launch {
            val fecha = System.currentTimeMillis()
            val id = dao.insertar(Movimiento(fuerzaG = g, fecha = fecha)).toInt()

            mensaje = try {
                val respuesta = RetrofitClient.api.enviar(MovimientoRequest(g, fecha))
                if (respuesta.isSuccessful) {
                    dao.marcarEnviado(id)
                    "🎄 Enviado a la API"
                } else {
                    "Error del servidor: ${respuesta.code()}"
                }
            } catch (e: UnknownHostException) {
                "No se encontró el servidor"
            } catch (e: ConnectException) {
                "No se pudo conectar. ¿Está encendida la API?"
            } catch (e: SocketTimeoutException) {
                "El servidor tardó demasiado"
            } catch (e: IOException) {
                "Sin conexión a internet"
            }
        }
    }
}
