package mx.edu.utez.detectormovimeinto.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    // 10.0.2.2 = localhost de tu PC visto desde el emulador.
    // Con teléfono físico pon la IP de tu PC, por ejemplo "http://192.168.1.50:8080/api/"
    private const val BASE_URL = "http://10.0.2.2:8080/api/"

    private val cliente = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(5, TimeUnit.SECONDS)
        .build()

    val api: MovimientoApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(cliente)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MovimientoApi::class.java)
    }
}
