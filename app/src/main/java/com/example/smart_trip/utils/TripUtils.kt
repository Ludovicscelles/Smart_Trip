package com.example.smart_trip.utils

import com.example.smart_trip.model.TripModel
import com.example.smart_trip.model.TripPlaceModel
import com.example.smart_trip.model.TripSummaryModel
import com.example.smart_trip.model.TripExpenseModel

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