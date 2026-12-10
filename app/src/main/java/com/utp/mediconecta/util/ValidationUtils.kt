package com.utp.mediconecta.util

object ValidationUtils {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val WHITESPACE_REGEX = Regex("\\s+")

    fun isValidEmail(email: String): Boolean = EMAIL_REGEX.matches(email.trim())

    fun splitFullName(fullName: String): Pair<String, String> {
        val clean = fullName.trim()
        if (clean.isEmpty()) return "" to ""
        val parts = clean.split(WHITESPACE_REGEX, limit = 2)
        return parts[0] to parts.getOrElse(1) { "" }
    }

    fun buildInitials(nombre: String?, apellido: String?): String =
        listOf(nombre?.trim()?.firstOrNull(), apellido?.trim()?.firstOrNull())
            .filterNotNull()
            .joinToString("")
            .uppercase()
            .ifBlank { "MC" }
}
