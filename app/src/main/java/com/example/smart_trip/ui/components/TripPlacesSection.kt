package com.example.smart_trip.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_trip.model.TripPlaceModel

@Composable
fun TripPlacesSection(
    places: List<TripPlaceModel>,
    onSeeAllClick: () -> Unit,
    onPlaceClick: (TripPlaceModel) -> Unit,
    onCheckedChange: (TripPlaceModel, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
        val extractPlaces = places.take(3)

        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
           SectionHeader(
                title = "Lieux à visiter",
                onActionClick = onSeeAllClick,
            )

            // Liste des lieux
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(16.dp),
                shadowElevation = 2.dp
            ) {
                Column {

                    if (places.isEmpty()) {
                        Text(
                            text = "Aucun lieu ajouté pour ce voyage.",
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Normal,
                                fontSize = 16.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    } else {
                        extractPlaces.forEachIndexed { index, place ->
                            TripPlaceItem(
                                place = place,
                                onClick = { onPlaceClick(place) },
                                onVisitedChange = { visited ->
                                    onCheckedChange(place, visited)
                                },
                                showDivider = index < extractPlaces.size - 1
                            )
                        }
                    }
                }
            }
        }
    }

