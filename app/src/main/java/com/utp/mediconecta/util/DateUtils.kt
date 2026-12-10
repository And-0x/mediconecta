package com.utp.mediconecta.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateUtils {
    private val locale = Locale.forLanguageTag("es-PA")
    private val iso = DateTimeFormatter.ISO_LOCAL_DATE
    private val prettyFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy", locale)
    private val monthFormatter = DateTimeFormatter.ofPattern("MMM", locale)

    fun pretty(isoDate: String): String = runCatching {
        LocalDate.parse(isoDate, iso).format(prettyFormatter)
    }.getOrDefault(isoDate)

    fun day(isoDate: String): String = runCatching {
        LocalDate.parse(isoDate, iso).dayOfMonth.toString().padStart(2, '0')
    }.getOrDefault("--")

    fun month(isoDate: String): String = runCatching {
        LocalDate.parse(isoDate, iso).format(monthFormatter).replace(".", "")
    }.getOrDefault("---")

    fun isUpcoming(isoDate: String): Boolean = runCatching {
        !LocalDate.parse(isoDate, iso).isBefore(LocalDate.now())
    }.getOrDefault(false)
}
