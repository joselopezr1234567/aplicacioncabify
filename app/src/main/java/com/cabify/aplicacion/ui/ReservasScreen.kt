@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.cabify.aplicacion.ui



import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cabify.aplicacion.domain.model.TripOffer

@Composable
fun ReservasScreen(
    offers: List<TripOffer>,
    onAcceptTap: (TripOffer) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reservas aceptables") },
                navigationIcon = {
                    Text(
                        "< Atrás",
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .clickable { onBack() }
                    )
                }
            )
        }
    ) { pad ->
        if (offers.isEmpty()) {
            Box(Modifier.padding(pad).padding(16.dp)) {
                Text("Sin ofertas que cumplan tus parámetros (aún).")
            }
        } else {
            LazyColumn(
                contentPadding = pad,
                modifier = Modifier.fillMaxSize(),
            ) {
                items(offers) { o ->
                    Card(
                        modifier = Modifier
                            .padding(12.dp)
                            .fillMaxWidth()
                            .clickable { onAcceptTap(o) }
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text("Hora: ${o.pickupTimeEpoch?.let { "≈ $it" } ?: "N/D"}")
                            Text("Comuna: ${o.destinationComuna ?: "N/D"}")
                            Text("Distancia: ${o.distanceKm?.let { "%.1f km".format(it) } ?: "N/D"}")
                            Text("Precio: ${o.priceClp?.let { "$ $it" } ?: "N/D"}")
                            Text("$/km: ${o.pricePerKm?.let { "%.0f".format(it) } ?: "N/D"}")
                            Spacer(Modifier.height(8.dp))
                            Button(onClick = { onAcceptTap(o) }) { Text("Ir a aceptar") }
                        }
                    }
                }
            }
        }
    }
}
