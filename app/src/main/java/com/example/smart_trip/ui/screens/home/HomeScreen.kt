package com.example.smart_trip.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import  androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.smart_trip.ui.theme.PaleGray
import androidx.compose.runtime.remember
import com.example.smart_trip.R.drawable.default_image
import com.example.smart_trip.data.expenses
import com.example.smart_trip.data.places
import com.example.smart_trip.data.trips
import com.example.smart_trip.model.DestinationWeather
import com.example.smart_trip.ui.components.CurrentWeatherGeneralCard
import com.example.smart_trip.ui.components.QuickActionsCard
import com.example.smart_trip.ui.components.ScreenTitle
import com.example.smart_trip.ui.components.SectionHeader
import com.example.smart_trip.ui.components.SmartTripTopAppBar
import com.example.smart_trip.ui.components.TripSummaryCard
import com.example.smart_trip.utils.getTripSummary
import com.example.smart_trip.ui.components.TripListItem
import com.example.smart_trip.utils.getLastCompletedTrip
import com.example.smart_trip.utils.getNextTrip


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(
    onAddATrip: () -> Unit,
    onAddPlace: () -> Unit,
    onAddExpense: () -> Unit,
    onAddPhoto: () -> Unit,
    onViewDetailTrip: (Long) -> Unit,
    onViewAllTrips: () -> Unit,
    onViewWeather: () -> Unit,
) {

    val nextTrip = getNextTrip(trips)

    val lastTrip = getLastCompletedTrip(trips)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = PaleGray,
        topBar = {
            SmartTripTopAppBar(
                onNotificationClick = { /* Handle notification click */ },
                onBackClick = null,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            ScreenTitle(
                title = "Bonjour Lucie",
                subTitle = "Prête pour votre prochaine aventure ?"
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Calculate trip summary
            if (nextTrip != null) {
                val tripSummary = remember(nextTrip, places, expenses) {
                    getTripSummary(nextTrip, places, expenses)
                }

                SectionHeader(
                    title = "Prochain Voyage",
                    onActionClick = { onViewDetailTrip(nextTrip.id) },
                )

                Image(
                    painter = painterResource(
                        id = nextTrip.imageResId ?: default_image,
                    ),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(20.dp))

                TripSummaryCard(
                    remainingBudget = tripSummary.remainingBudget,
                    visitedPlaces = tripSummary.visitedPlaces,
                    totalPlaces = tripSummary.totalPlaces,
                    durationDays = nextTrip.durationDays,
                    currency = nextTrip.currency
                )

                Spacer(modifier = Modifier.height(16.dp))

                SectionHeader(
                    title = "Météo à ${nextTrip.destination}",
                    actionText = "Voir plus",
                    onActionClick = onViewWeather
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    CurrentWeatherGeneralCard(
                        weather = DestinationWeather(
                            locationLabel = nextTrip.destination,
                            currentTemp = 25,
                            feelsLike = 28,
                            humidity = 60,
                            windSpeed = 5,
                            dailyForecast = listOf(),
                            hourlyForecast = listOf(),
                            tips = listOf(),
                            condition = "Ensoleillé",
                        )
                    )
                }
            } else {
                SectionHeader(
                    title = "Prochain Voyage",
                )
                Text(
                    text = "Aucun Voyage prévu.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            SectionHeader(
                title = "Actions rapides"
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            QuickActionsCard(
                onAddATrip = onAddATrip,
                onAddPlace = onAddPlace,
                onAddExpense = onAddExpense,
                onAddPhoto = onAddPhoto,
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            SectionHeader(
                title = "Mes voyages",
                actionText = "Voir tout",
                onActionClick = onViewAllTrips
            )

            if (lastTrip != null) {
                TripListItem(
                    trip = lastTrip,
                    onClick = { onViewDetailTrip(lastTrip.id) },
                )
            } else {
                Text(
                    text = "Aucun voyage terminé.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}