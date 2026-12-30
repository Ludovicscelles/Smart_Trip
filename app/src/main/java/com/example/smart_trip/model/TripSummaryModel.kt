package com.example.smart_trip.model

data class TripSummaryModel(
    val trip: TripModel,
    val places: List<TripPlaceModel>,
    val expenses: List<TripExpenseModel>,
) {
    val spentBudget: Double
        get() = expenses.sumOf { it.amount }

    val remainingBudget: Double
        get() = trip.initialBudget - spentBudget

    val totalPlaces: Int
        get() = places.size

    val visitedPlaces: Int
        get() = places.count { it.isVisited }

}