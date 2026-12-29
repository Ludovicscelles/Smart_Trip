package com.example.smart_trip.ui.components

import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.smart_trip.data.expenses
import android.os.Build

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
private fun TripExpensesSectionPreview() {
    TripExpensesSection(
        expenses = expenses.filter { it.tripId == 1L },
        onExpenseClick = {},
        onSeeAllClick = {}
    )
}