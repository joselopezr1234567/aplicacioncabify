package com.cabify.aplicacion.domain.model


data class UserPrefs(
    val comunaDestinoAceptada: String?,
    val minPricePerKm: Double?,   // para reservas
    val rangoValorMin: Int?,      // viajes de momento
    val rangoValorMax: Int?
)
