package com.example.smart_trip.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.smart_trip.model.TripPlaceModel
import com.example.smart_trip.ui.theme.Turquoise

@Composable
fun TripPlacesSection(
    places: List<TripPlaceModel>,
    onSeeAllClick: () -> Unit,
    onPlaceClick: (TripPlaceModel) -> Unit,
    onCheckedChange: (TripPlaceModel, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            Row(
                // 1. En-tête de la section
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Lieux à visiter",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                TextButton(
                    onClick = onSeeAllClick,
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = Color.Transparent,
                        contentColor = Turquoise
                    ),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Voir tout >",
                    )
                }
            }

            // 2. Liste des lieux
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
                        places.take(3).forEach { tripPlace ->
                            TripPlaceItem(
                                place = tripPlace,
                                onClick = { onPlaceClick(tripPlace) },
                                onVisitedChange = { visited ->
                                    onCheckedChange(tripPlace, visited)
                                },
                            )
                        }
                    }
                }
            }
        }
    }

