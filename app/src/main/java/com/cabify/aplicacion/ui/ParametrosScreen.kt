@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.cabify.aplicacion.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cabify.aplicacion.domain.model.UserPrefs

@Composable
fun ParametrosScreen(
    prefs: UserPrefs,
    onSave: (UserPrefs) -> Unit,
    onGoReservas: () -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onOpenNotificationAccess: () -> Unit
) {
    var comuna by remember { mutableStateOf(prefs.comunaDestinoAceptada.orEmpty()) }
    var minPpk by remember { mutableStateOf(prefs.minPricePerKm?.toString().orEmpty()) }
    var rangoMin by remember { mutableStateOf(prefs.rangoValorMin?.toString().orEmpty()) }
    var rangoMax by remember { mutableStateOf(prefs.rangoValorMax?.toString().orEmpty()) }

    val scroll = rememberScrollState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Parámetros") }) }
    ) { pad ->
        Column(
            Modifier
                .padding(pad)
                .fillMaxSize()
                .verticalScroll(scroll)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // ------- RESERVAS (por hora/día) -------
            OutlinedTextField(
                value = comuna,
                onValueChange = { comuna = it },
                label = { Text("Comuna destino (reservas)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions.Default,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = minPpk,
                onValueChange = { minPpk = it },
                label = { Text("Mínimo $/km (reservas)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions.Default,
                modifier = Modifier.fillMaxWidth()
            )

            Divider(thickness = 1.dp)

            // ------- VIAJES DE MOMENTO (rango CLP) -------
            Text("Viajes de momento (rango CLP):", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = rangoMin,
                onValueChange = { rangoMin = it },
                label = { Text("Valor mínimo (CLP)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions.Default,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = rangoMax,
                onValueChange = { rangoMax = it },
                label = { Text("Valor máximo (CLP)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions.Default,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            // ------- ACCIONES -------
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = {
                    onSave(
                        UserPrefs(
                            comunaDestinoAceptada = comuna.ifBlank { null },
                            minPricePerKm = minPpk.toDoubleOrNull(),
                            rangoValorMin = rangoMin.toIntOrNull(),
                            rangoValorMax = rangoMax.toIntOrNull()
                        )
                    )
                }) { Text("Guardar") }

                OutlinedButton(onClick = onGoReservas) { Text("Ver reservas") }
            }

            Spacer(Modifier.height(12.dp))

            // ------- PERMISOS -------
            Text("Permisos requeridos", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onOpenAccessibilitySettings) { Text("Accesibilidad") }
                OutlinedButton(onClick = onOpenNotificationAccess) { Text("Notificaciones") }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}
