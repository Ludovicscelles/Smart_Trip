package com.example.smart_trip.ui.components

import com.example.smart_trip.R
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun RestaurantIcon() {
    ModelIcon(
        painterId = R.drawable.restaurant_24,
        color = Color(0xFFFF8055),
        contentDescription = "Restaurant Icon",
    )
}

@Composable
fun TransportIcon(){
    ModelIcon(
        painterId = R.drawable.directions_bus,
        color = Color(0xFF4D91F7),
        contentDescription = "Transport Icon",
    )
}

@Composable
fun AccommodationIcon(){
    ModelIcon(
        painterId = R.drawable.outline_hotel_24,
        color = Color(0xFF9575CD),
        contentDescription = "Accommodation Icon",
    )
}

@Composable
fun ActivitiesIcon(){
    ModelIcon(
        painterId = R.drawable.outline_local_activity_24,
        color = Color(0xFFEC6494),
        contentDescription = "Activities Icon",
    )
}

@Composable
fun ShoppingIcon(){
    ModelIcon(
        painterId = R.drawable.outline_shopping_bag_24,
        color = Color(0xFF66BB6A),
        contentDescription = "Shopping Icon",
    )
}

@Composable
fun OtherIcon(){
    ModelIcon(
        painterId = R.drawable.outline_more_horiz_24,
        color = Color(0xFF90A4AE),
        contentDescription = "Other Icon",
    )
}