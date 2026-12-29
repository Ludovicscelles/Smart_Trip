package com.example.smart_trip.ui.components

import androidx.compose.runtime.Composable
import com.example.smart_trip.model.ExpenseCategory

@Composable
fun ExpenseCategoryIcon(
    category: ExpenseCategory
){

   when(category) {
        ExpenseCategory.TRANSPORT -> TransportIcon()
        ExpenseCategory.ACCOMMODATION -> AccommodationIcon()
        ExpenseCategory.FOOD -> RestaurantIcon()
        ExpenseCategory.ACTIVITIES -> ActivitiesIcon()
        ExpenseCategory.SHOPPING -> ShoppingIcon()
        ExpenseCategory.OTHER -> OtherIcon()
    }
}