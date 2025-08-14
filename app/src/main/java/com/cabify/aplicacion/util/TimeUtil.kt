package com.cabify.aplicacion.util

import java.time.*
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

object TimeUtil {
    private val fmt = DateTimeFormatter.ofPattern("H:mm")

    fun todayTimeToEpoch(hhmm: String): Long? {
        return try {
            val localTime = LocalTime.parse(hhmm.trim(), fmt)
            val today = LocalDate.now()
            val zdt = ZonedDateTime.of(today, localTime, ZoneId.systemDefault())
            zdt.toInstant().toEpochMilli()
        } catch (_: DateTimeParseException) {
            null
        }
    }
}
