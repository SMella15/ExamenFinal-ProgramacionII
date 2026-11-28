
package com.example.registromedidores.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Medicion::class],
    version = 1,
    exportSchema = false
)
abstract class MedicionDatabase : RoomDatabase() {

    abstract fun medicionDao(): MedicionDao

    companion object {

        @Volatile
        private var instancia: MedicionDatabase? = null

        fun obtenerBaseDatos(context: Context): MedicionDatabase {
            return instancia ?: synchronized(this) {
                val baseDatos = Room.databaseBuilder(
                    context.applicationContext,
                    MedicionDatabase::class.java,
                    "mediciones_db"
                ).build()

                instancia = baseDatos
                baseDatos
            }
        }
    }
}
