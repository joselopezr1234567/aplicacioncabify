package com.cabify.aplicacion.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cabify.aplicacion.data.OfferParser
import com.cabify.aplicacion.domain.Filter
import com.cabify.aplicacion.domain.model.TripOffer
import com.cabify.aplicacion.domain.model.UserPrefs
import com.cabify.aplicacion.util.AppBus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _prefs = MutableStateFlow(
        UserPrefs(
            comunaDestinoAceptada = null,
            minPricePerKm = null,
            rangoValorMin = null,
            rangoValorMax = null
        )
    )
    val prefs: StateFlow<UserPrefs> = _prefs.asStateFlow()

    private val _acceptedOffers = MutableStateFlow<List<TripOffer>>(emptyList())
    val acceptedOffers: StateFlow<List<TripOffer>> = _acceptedOffers.asStateFlow()

    init {
        // Recibe líneas visibles de la UI (Accesibilidad)
        viewModelScope.launch {
            AppBus.uiLines.collect { lines ->
                handleUiLines(lines)
            }
        }
        // Recibe títulos/textos desde notificaciones
        viewModelScope.launch {
            AppBus.notify.collect { (title, text) ->
                handleNotification(title, text)
            }
        }
    }

    fun updatePrefs(p: UserPrefs) {
        _prefs.value = p
        // (opcional) re-filtrar cache si la mantienes
    }

    private fun handleUiLines(lines: List<String>) {
        val parsed = OfferParser.fromLines(lines)
        filterAndPublish(parsed)
    }

    private fun handleNotification(title: String, text: String) {
        val parsed = OfferParser.fromNotification(title, text)
        filterAndPublish(parsed)
    }

    private fun filterAndPublish(candidates: List<TripOffer>) {
        val p = _prefs.value
        val accepted = candidates
            .filter { Filter.accept(it, p) }
            .sortedBy { it.pickupTimeEpoch ?: Long.MAX_VALUE }
        _acceptedOffers.update { accepted }
    }
}
