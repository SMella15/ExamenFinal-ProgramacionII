
package com.example.registromedidores.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.registromedidores.R
import com.example.registromedidores.data.Medicion

@Composable
fun PantallaListado(
    mediciones: List<Medicion>,
    alAgregar: () -> Unit
) {
    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = alAgregar
            ) {
                Text(stringResource(R.string.agregar))
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.titulo_listado),
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (mediciones.isEmpty()) {
                Text(stringResource(R.string.sin_registros))
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(mediciones, key = { it.id }) { medicion ->
                        FilaMedicion(medicion)
                    }
                }
            }
        }
    }
}

@Composable
fun FilaMedicion(medicion: Medicion) {

    val icono = when (medicion.tipo) {
        "agua" -> R.drawable.ic_agua
        "luz" -> R.drawable.ic_luz
        else -> R.drawable.ic_gas
    }

    val nombre = when (medicion.tipo) {
        "agua" -> R.string.agua
        "luz" -> R.string.luz
        else -> R.string.gas
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(icono),
                contentDescription = stringResource(nombre),
                modifier = Modifier.size(32.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(nombre),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(text = medicion.fecha)
            }

            Text(text = medicion.lectura.toString())
        }
    }
}
