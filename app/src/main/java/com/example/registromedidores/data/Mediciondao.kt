
package com.example.registromedidores.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicionDao {

    // Guarda una nueva medición.
    @Insert
    suspend fun insertar(medicion: Medicion)

    // Obtiene todas las mediciones registradas.
    @Query("SELECT * FROM mediciones ORDER BY fecha DESC, id DESC")
    fun obtenerMediciones(): Flow<List<Medicion>>
}
