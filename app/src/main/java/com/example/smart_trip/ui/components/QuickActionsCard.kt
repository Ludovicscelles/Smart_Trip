package com.example.smart_trip.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_trip.R
import com.example.smart_trip.ui.theme.BrightBlue
import com.example.smart_trip.ui.theme.PaleBlue2
import com.example.smart_trip.ui.theme.PaleGreen
import com.example.smart_trip.ui.theme.PaleOrange
import com.example.smart_trip.ui.theme.PalePurple

@Composable
fun QuickActionsCard(
    onAddATrip: () -> Unit,
    onAddPlace: () -> Unit,
    onAddExpense: () -> Unit,
    onAddPhoto: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        QuickAction(
            modifier = Modifier.weight(1f),
            icon = {
                Image(
                    painter = painterResource(
                        id = R.drawable.suitcase_icon
                    ),
                    contentDescription = "Ajouter un voyage",
                    modifier = Modifier
                        .size(32.dp)
                )
            },
            label = "Nouveau\nvoyage",
            backgroundColor = PaleGreen,
            onClick = onAddATrip
        )
        QuickAction(
            modifier = Modifier.weight(1f),
            icon = {
                Icon(
                    imageVector = Icons.Default.Place,
                    "Ajouter un lieu",
                    modifier = Modifier.size(32.dp),
                    tint = BrightBlue,
                )
            },
            label = "Ajouter\nun lieu",
            backgroundColor = PaleBlue2,
            onClick = onAddPlace
        )
        QuickAction(
            modifier = Modifier.weight(1f),
            icon = {
                Image(
                    painter = painterResource(
                        id = R.drawable.plus
                    ),
                    contentDescription = "Ajouter une dépense",
                    modifier = Modifier
                        .size(28.dp)
                )
            },
            label = "Ajouter\nune dépense",
            backgroundColor = PaleOrange,
            onClick = onAddExpense
        )

        QuickAction(
            modifier = Modifier.weight(1f),
            icon = {
                Image(
                    painter = painterResource(
                        id = R.drawable.camera
                    ),
                    contentDescription = "Ajouter une photo",
                    modifier = Modifier
                        .size(32.dp)
                )
            },
            label = "Ajouter\nune photo",
            backgroundColor = PalePurple,
            onClick = onAddPhoto
        )
    }
}

@Composable
private fun QuickAction(
    icon: @Composable () -> Unit,
    label: String,
    backgroundColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .height(100.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .padding(horizontal = 4.dp, vertical = 8.dp)
    ) {
        icon()
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 15.sp
        )
    }
}

