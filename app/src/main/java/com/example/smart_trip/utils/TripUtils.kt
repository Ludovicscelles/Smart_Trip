package com.example.smart_trip.utils

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.smart_trip.model.TripModel
import com.example.smart_trip.model.TripPlaceModel
import com.example.smart_trip.model.TripSummaryModel
import com.example.smart_trip.model.TripExpenseModel
import java.time.LocalDate

fun getTripSummary(
    trip: TripModel,
    places: List<TripPlaceModel>,
    expenses: List<TripExpenseModel>
): TripSummaryModel {
    return TripSummaryModel(
        trip = trip,
        places = places.filter { it.tripId == trip.id },
        expenses = expenses.filter { it.tripId == trip.id }
    )
}

@RequiresApi(Build.VERSION_CODES.O)
fun getLastCompletedTrip(
    trips: List<TripModel>
): TripModel? {
    val today = LocalDate.now()

    return trips
        .filter { it.endDate.isBefore(today) }
        .maxByOrNull { it.endDate }
}

@RequiresApi(Build.VERSION_CODES.O)
fun getNextTrip(
    trips: List<TripModel>
): TripModel? {
    val today = LocalDate.now()

    return trips
        .filter { !it.startDate.isBefore(today) }
        .minByOrNull { it.startDate }
}