package com.example.smart_trip.utils

import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

fun formatCurrency(
    amount: Double,
    currency: String = "EUR",
): String {
    val locale = when (currency) {
        "EUR" -> Locale.FRANCE
        "USD" -> Locale.US
        "GBP" -> Locale.UK
        "JPY" -> Locale.JAPAN
        else -> Locale.getDefault()
    }

    val selectedCurrency = Currency.getInstance(currency)

    return NumberFormat.getCurrencyInstance(locale).apply {
        this.currency = selectedCurrency
        minimumFractionDigits = selectedCurrency.defaultFractionDigits
        maximumFractionDigits = selectedCurrency.defaultFractionDigits
    }.format(amount)
}