package com.cabify.aplicacion.domain.model

data class TripOffer(
    val id: String,
    val pickupTimeEpoch: Long?,   // usado para ordenar por hora
    val destinationComuna: String?,
    val distanceKm: Double?,
    val priceClp: Int?,
    val pricePerKm: Double?
)
