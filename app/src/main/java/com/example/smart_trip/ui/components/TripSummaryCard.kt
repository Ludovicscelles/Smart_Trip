package com.example.smart_trip.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.WorkOutline
import com.example.smart_trip.R
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_trip.ui.theme.BrightBlue
import com.example.smart_trip.ui.theme.PaleBlue
import com.example.smart_trip.utils.formatCurrency


@Composable
fun TripSummaryCard(
    remainingBudget: Double,
    visitedPlaces: Int,
    totalPlaces: Int,
    durationDays: Long,
    currency: String = "EUR",
    modifier: Modifier = Modifier
) {

    Row(

        modifier = modifier
            .fillMaxWidth()
            .height(65.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(PaleBlue)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Budget restant
        TripSummaryItem(
            value = formatCurrency(remainingBudget, currency),
            valueColor = if (remainingBudget <0) {
                Color.Red
            } else {
                Color.Unspecified
            },
            label = "restant",
            icon = {
                Image(
                    painter = painterResource(
                        id = R.drawable.suitcase_icon
                    ),
                    contentDescription = null,
                    modifier = Modifier
                        .size(28.dp)
                )
            }
        )

        VerticalDivider(
            modifier = Modifier.height(35.dp),
            thickness = 1.dp,
            color = Color.LightGray
        )

        // Lieux visités
        TripSummaryItem(
            value = "$visitedPlaces / $totalPlaces",
            label = "lieux visités",
            icon = {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                    tint = BrightBlue,
                )
            }
        )

        VerticalDivider(
            modifier = Modifier.height(35.dp),
            thickness = 1.dp,
            color = Color.LightGray
        )

        // Jours de voyage
        TripSummaryItem(
            value = "$durationDays ${if (durationDays == 1L) "jour" else "jours"}",
            label = "de voyage",
            icon = {
                Icon(
                    imageVector = Icons.Default.WorkOutline,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                )
            }
        )
    }
}


@Composable
private fun TripSummaryItem(
    value: String,
    label: String,
    icon: @Composable () -> Unit,
    valueColor: Color = Color.Unspecified
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        icon()

        Column {
            Text(
                text = value,
                fontWeight = FontWeight.Bold,
                lineHeight = 18.sp,
                color = valueColor
            )
            Text(
                text = label,
                fontSize = 12.sp,
                lineHeight = 14.sp,
                color = valueColor
            )
        }
    }
}
