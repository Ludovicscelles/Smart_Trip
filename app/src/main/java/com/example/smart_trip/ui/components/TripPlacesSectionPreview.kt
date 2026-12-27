package com.example.smart_trip.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.smart_trip.data.places

@Preview(showBackground = true)
@Composable
private fun TripPlacesSectionPreview() {
    TripPlacesSection(
        places = places.filter { it.tripId == 4L },
        onSeeAllClick = {},
        onPlaceClick = {},
        onCheckedChange = { _, _ -> }
    )
}