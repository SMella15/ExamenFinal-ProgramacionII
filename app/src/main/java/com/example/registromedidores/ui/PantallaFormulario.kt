
package com.example.registromedidores.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.registromedidores.R
import java.time.LocalDate

@Composable
fun PantallaFormulario(
    alGuardar: (String, Double, String) -> Unit,
    alVolver: () -> Unit
) {
    var tipo by rememberSaveable { mutableStateOf("agua") }
    var lectura by rememberSaveable { mutableStateOf("") }
    var fecha by rememberSaveable {
        mutableStateOf(LocalDate.now().toString())
    }
    var error by rememberSaveable { mutableStateOf(false) }

    val tipos = listOf(
        "agua" to R.string.agua,
        "luz" to R.string.luz,
        "gas" to R.string.gas
    )

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.titulo_formulario),
                style = MaterialTheme.typography.headlineSmall
            )

            OutlinedTextField(
                value = lectura,
                onValueChange = { lectura = it },
                label = {
                    Text(stringResource(R.string.lectura))
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = fecha,
                onValueChange = { fecha = it },
                label = {
                    Text(stringResource(R.string.fecha))
                },
                placeholder = {
                    Text(stringResource(R.string.formato_fecha))
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = stringResource(R.string.tipo_medidor),
                style = MaterialTheme.typography.titleMedium
            )

            tipos.forEach { (valor, nombre) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = tipo == valor,
                        onClick = { tipo = valor }
                    )
                    Text(stringResource(nombre))
                }
            }

            if (error) {
                Text(
                    text = stringResource(R.string.datos_invalidos),
                    color = MaterialTheme.colorScheme.error
                )
            }

            Button(
                onClick = {
                    val numero = lectura.trim()
                        .replace(',', '.')
                        .toDoubleOrNull()

                    val fechaValida = runCatching {
                        LocalDate.parse(fecha.trim())
                    }.isSuccess

                    if (numero != null &&
                        numero.isFinite() &&
                        numero >= 0 &&
                        fechaValida
                    ) {
                        error = false
                        alGuardar(tipo, numero, fecha.trim())
                    } else {
                        error = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.registrar))
            }

            OutlinedButton(
                onClick = alVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.volver))
            }
        }
    }
}
