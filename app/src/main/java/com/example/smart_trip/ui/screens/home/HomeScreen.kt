package com.example.smart_trip.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import  androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_trip.ui.theme.Turquoise
import com.example.smart_trip.ui.theme.PaleGray
import androidx.compose.runtime.remember
import com.example.smart_trip.R.drawable.logo_smarttrip
import com.example.smart_trip.R.drawable.notification_picto
import com.example.smart_trip.R.drawable.default_image
import com.example.smart_trip.data.expenses
import com.example.smart_trip.data.places
import com.example.smart_trip.data.trips
import com.example.smart_trip.model.DestinationWeather
import com.example.smart_trip.ui.components.CurrentWeatherGeneralCard
import com.example.smart_trip.ui.components.QuickActionsCard
import com.example.smart_trip.ui.components.SectionHeader
import com.example.smart_trip.ui.components.TripSummaryCard
import com.example.smart_trip.utils.getTripSummary
import com.example.smart_trip.R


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

    val trip = trips[0]

    // Calculate trip summary
    val tripSummary = remember(trip, places, expenses) {
        getTripSummary(trip, places, expenses)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PaleGray)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(
                    id = logo_smarttrip
                ),
                contentDescription = "Logo SmartTrip",
                modifier = Modifier
                    .height(50.dp),
                contentScale = ContentScale.Fit
            )
            Image(
                painter = painterResource(
                    id = notification_picto
                ),
                contentDescription = "Notifications",
                modifier = Modifier
                    .height(30.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Bonjour Lucie !",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold

        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Prête pour la prochaine aventure ?",
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(20.dp))

        SectionHeader(
            title = "Prochain Voyage",
            onActionClick = { onViewDetailTrip(trip.id) },
        )

        Image(
            painter = painterResource(
                id = trip.imageResId ?: default_image,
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
            durationDays = trip.durationDays
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader(
            title = "Météo à ${trip.destination}",
            actionText = "Voir plus",
            onActionClick = { onViewWeather() },
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            CurrentWeatherGeneralCard(
                weather = DestinationWeather(
                    locationLabel = trip.destination,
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
            title = "Mes voyages"
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(
                        id = R.drawable.destination_lisbonne
                    ),

                    contentDescription = "Mes voyages",
                    modifier = Modifier
                        .height(60.dp)
                        .clip(
                            RoundedCornerShape(
                                topStart = 10.dp,
                                bottomStart = 10.dp,
                            )
                        )
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "Lisbonne",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 24.sp
                    )

                    Text(
                        text = "4 déc. -> 8 déc. 2026",
                        fontSize = 16.sp,
                        lineHeight = 14.sp
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = ">",
                    fontSize = 32.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}
