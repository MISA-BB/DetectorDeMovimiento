package mx.edu.utez.detectormovimeinto.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

data class MovimientoRequest(
    val fuerzaG: Float,
    val fecha: Long
)

interface MovimientoApi {
    @POST("movimientos")
    suspend fun enviar(@Body request: MovimientoRequest): Response<Unit>
}
