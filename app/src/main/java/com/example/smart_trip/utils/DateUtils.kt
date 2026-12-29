package com.example.smart_trip.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
private val shortDateFormatter =
    DateTimeFormatter.ofPattern("d MMM", Locale.FRANCE)

@RequiresApi(Build.VERSION_CODES.O)
private val longDateFormatter =
    DateTimeFormatter.ofPattern("d MMM yyyy", Locale.FRANCE)

@RequiresApi(Build.VERSION_CODES.O)
fun formatDateRange(
    startDate: LocalDate,
    endDate: LocalDate
): Pair<String, String> {

    val startFormatter = if (startDate.year == endDate.year) {
        shortDateFormatter
    } else {
        longDateFormatter
    }
    return Pair(
        startDate.format(startFormatter),
        endDate.format(longDateFormatter)
    )
}

@RequiresApi(value = Build.VERSION_CODES.O)
fun formatDate(date: LocalDate): String {
    return date.format(longDateFormatter)
}
