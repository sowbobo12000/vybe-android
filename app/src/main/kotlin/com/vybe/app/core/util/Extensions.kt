package com.vybe.app.core.util

import java.text.NumberFormat
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Currency
import java.util.Locale

fun Long.toRelativeTimeString(): String {
    val now = Instant.now()
    val then = Instant.ofEpochMilli(this)
    val minutes = ChronoUnit.MINUTES.between(then, now)
    val hours = ChronoUnit.HOURS.between(then, now)
    val days = ChronoUnit.DAYS.between(then, now)

    return when {
        minutes < 1 -> "Just now"
        minutes < 60 -> "${minutes}m ago"
        hours < 24 -> "${hours}h ago"
        days < 7 -> "${days}d ago"
        days < 30 -> "${days / 7}w ago"
        days < 365 -> "${days / 30}mo ago"
        else -> "${days / 365}y ago"
    }
}

fun Long.toFormattedDate(): String {
    val dateTime = LocalDateTime.ofInstant(
        Instant.ofEpochMilli(this),
        ZoneId.systemDefault(),
    )
    val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy")
    return dateTime.format(formatter)
}

fun Long.toFormattedDateTime(): String {
    val dateTime = LocalDateTime.ofInstant(
        Instant.ofEpochMilli(this),
        ZoneId.systemDefault(),
    )
    val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy h:mm a")
    return dateTime.format(formatter)
}

fun Long.toMessageTime(): String {
    val dateTime = LocalDateTime.ofInstant(
        Instant.ofEpochMilli(this),
        ZoneId.systemDefault(),
    )
    val formatter = DateTimeFormatter.ofPattern("h:mm a")
    return dateTime.format(formatter)
}

fun Double.toCurrencyString(currencyCode: String = "USD"): String {
    val format = NumberFormat.getCurrencyInstance(Locale.US)
    format.currency = Currency.getInstance(currencyCode)
    format.maximumFractionDigits = if (this % 1.0 == 0.0) 0 else 2
    return format.format(this)
}

fun Int.toCompactString(): String = when {
    this < 1_000 -> "$this"
    this < 1_000_000 -> "${this / 1_000}K"
    else -> "${this / 1_000_000}M"
}

fun Float.toMannerTempEmoji(): String = when {
    this < 30f -> "🥶"
    this < 35f -> "😐"
    this < 37f -> "😊"
    this < 40f -> "😄"
    this < 50f -> "🔥"
    else -> "🌟"
}

fun String.toInitials(): String {
    return split(" ")
        .take(2)
        .mapNotNull { it.firstOrNull()?.uppercase() }
        .joinToString("")
}
