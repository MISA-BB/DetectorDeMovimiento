package mx.edu.utez.detectormovimeinto.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movimientos")
data class Movimiento(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fuerzaG: Float,
    val fecha: Long,
    val enviado: Boolean = false
)
