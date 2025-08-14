package com.cabify.aplicacion.domain



import com.cabify.aplicacion.domain.model.TripOffer
import com.cabify.aplicacion.domain.model.UserPrefs

object Filter {
    fun accept(o: TripOffer, p: UserPrefs): Boolean {
        val comunaOk = p.comunaDestinoAceptada?.let { it.equals(o.destinationComuna ?: "", true) } ?: true
        val ppkOk = p.minPricePerKm?.let { min -> (o.pricePerKm ?: 0.0) >= min } ?: true
        val rangoOk = when {
            p.rangoValorMin != null && p.rangoValorMax != null && o.priceClp != null ->
                o.priceClp in p.rangoValorMin..p.rangoValorMax
            else -> true
        }
        return comunaOk && ppkOk && rangoOk
    }
}
