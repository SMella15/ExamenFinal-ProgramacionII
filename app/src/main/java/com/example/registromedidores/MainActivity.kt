
package com.example.registromedidores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.registromedidores.ui.PantallaListado
import com.example.registromedidores.ui.PantallaFormulario
import com.example.registromedidores.ui.theme.RegistroMedidoresTheme
import com.example.registromedidores.viewmodel.MedicionViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RegistroMedidoresTheme {
                NavegacionApp()
            }
        }
    }
}

@Composable
fun NavegacionApp() {

    val navController = rememberNavController()
    val modelo: MedicionViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "listado"
    ) {
        composable("listado") {
            PantallaListado(
                mediciones = modelo.mediciones,
                alAgregar = {
                    navController.navigate("formulario")
                }
            )
        }

        composable("formulario") {
            PantallaFormulario(
                alGuardar = { tipo, lectura, fecha ->
                    modelo.guardarMedicion(tipo, lectura, fecha) {
                        navController.popBackStack()
                    }
                },
                alVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}
