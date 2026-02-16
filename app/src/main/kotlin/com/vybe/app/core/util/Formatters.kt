package com.vybe.app.core.util

import java.text.DecimalFormat

object Formatters {

    private val priceFormat = DecimalFormat("#,##0.##")
    private val compactFormat = DecimalFormat("#,##0")

    fun formatPrice(price: Double, showCurrency: Boolean = true): String {
        val formatted = priceFormat.format(price)
        return if (showCurrency) "$$formatted" else formatted
    }

    fun formatDistance(distanceKm: Double): String = when {
        distanceKm < 1.0 -> "${(distanceKm * 1000).toInt()}m"
        distanceKm < 10.0 -> "${DecimalFormat("#.#").format(distanceKm)}km"
        else -> "${distanceKm.toInt()}km"
    }

    fun formatMannerTemp(temp: Float): String {
        return "${DecimalFormat("#0.0").format(temp)}C"
    }

    fun formatPhoneNumber(phone: String): String {
        val cleaned = phone.replace(Regex("[^\\d]"), "")
        return when (cleaned.length) {
            10 -> "(${cleaned.substring(0, 3)}) ${cleaned.substring(3, 6)}-${cleaned.substring(6)}"
            11 -> "+${cleaned[0]} (${cleaned.substring(1, 4)}) ${cleaned.substring(4, 7)}-${cleaned.substring(7)}"
            else -> phone
        }
    }

    fun formatMemberCount(count: Int): String = when {
        count < 1_000 -> "$count members"
        count < 1_000_000 -> "${compactFormat.format(count / 1_000)}K members"
        else -> "${compactFormat.format(count / 1_000_000)}M members"
    }

    fun formatListingCount(count: Int): String = when {
        count < 1_000 -> "$count listings"
        else -> "${compactFormat.format(count / 1_000)}K+ listings"
    }
}
