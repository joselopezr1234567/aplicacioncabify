package com.cabify.aplicacion.data



import com.cabify.aplicacion.domain.model.TripOffer
import com.cabify.aplicacion.util.TimeUtil
import java.util.regex.Pattern

object OfferParser {

    private val money = Pattern.compile("""\$?\s?([0-9\.\,]+)""")
    private val km = Pattern.compile("""([0-9]+(?:\.[0-9]+)?)\s?km""", Pattern.CASE_INSENSITIVE)
    private val time = Pattern.compile("""\b(\d{1,2}:\d{2})\b""")

    // Lista simple para detectar comuna en textos (ajústala a tus destinos frecuentes):
    private val comunaKeywords = listOf(
        "Santiago", "Providencia", "Las Condes", "Ñuñoa", "La Florida", "Maipú",
        "Puente Alto", "Independencia", "Recoleta", "La Reina", "Peñalolén"
    )

    fun fromLines(lines: List<String>): List<TripOffer> {
        if (lines.isEmpty()) return emptyList()
        val text = lines.joinToString("\n")
        return listOf(buildOffer(text))
    }

    fun fromNotification(title: String, text: String): List<TripOffer> {
        val full = "$title\n$text"
        return listOf(buildOffer(full))
    }

    private fun buildOffer(txt: String): TripOffer {
        val price = money.matcher(txt).let { if (it.find()) cleanInt(it.group(1)) else null }
        val kmVal = km.matcher(txt).let { if (it.find()) it.group(1)?.toDoubleOrNull() else null }
        val timeStr = time.matcher(txt).let { if (it.find()) it.group(1) else null }
        val comuna = guessComuna(txt)
        val epoch = timeStr?.let { TimeUtil.todayTimeToEpoch(it) }
        val ppk = if (price != null && kmVal != null && kmVal > 0) price / kmVal else null

        return TripOffer(
            id = "${timeStr ?: "N/A"}-${price ?: "N/A"}-${comuna ?: "N/A"}",
            pickupTimeEpoch = epoch,
            destinationComuna = comuna,
            distanceKm = kmVal,
            priceClp = price,
            pricePerKm = ppk
        )
    }

    private fun cleanInt(raw: String?): Int? =
        raw?.replace("[^0-9]".toRegex(), "")?.toIntOrNull()

    private fun guessComuna(txt: String): String? =
        comunaKeywords.firstOrNull { kw ->
            Regex("""\b${Regex.escape(kw)}\b""", RegexOption.IGNORE_CASE).containsMatchIn(txt)
        }
}
