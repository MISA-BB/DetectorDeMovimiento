package mx.edu.utez.detectormovimeinto.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MovimientoDao {

    @Insert
    suspend fun insertar(movimiento: Movimiento): Long

    @Query("SELECT * FROM movimientos ORDER BY fecha DESC")
    fun obtenerTodos(): Flow<List<Movimiento>>

    @Query("UPDATE movimientos SET enviado = 1 WHERE id = :id")
    suspend fun marcarEnviado(id: Int)

    @Query("DELETE FROM movimientos")
    suspend fun borrarTodo()
}
