
package com.example.registromedidores.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.registromedidores.data.Medicion
import com.example.registromedidores.data.MedicionDatabase
import kotlinx.coroutines.launch

class MedicionViewModel(application: Application) :
    AndroidViewModel(application) {

    private val dao = MedicionDatabase
        .obtenerBaseDatos(application)
        .medicionDao()

    var mediciones by mutableStateOf<List<Medicion>>(emptyList())
        private set

    init {
        viewModelScope.launch {
            dao.obtenerMediciones().collect { registros ->
                mediciones = registros
            }
        }
    }

    // Guarda una nueva medición en la base de datos.
    fun guardarMedicion(
        tipo: String,
        lectura: Double,
        fecha: String,
        alGuardar: () -> Unit
    ) {
        viewModelScope.launch {
            val medicion = Medicion(
                tipo = tipo,
                lectura = lectura,
                fecha = fecha
            )

            dao.insertar(medicion)
            alGuardar()
        }
    }
}
