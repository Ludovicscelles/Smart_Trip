package com.example.smart_trip.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smart_trip.model.TripExpenseModel

@RequiresApi(value = Build.VERSION_CODES.O)
@Composable
fun TripExpensesSection(
    expenses: List<TripExpenseModel>,
    onSeeAllClick: () -> Unit,
    onExpenseClick: (TripExpenseModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    val recentExpenses = remember(expenses) {
        expenses
            .sortedByDescending { it.date }
            .take(2)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
    ) {

        // 1. En-tête de la section
        SectionHeader(
            title = "Dépenses récentes",
            onActionClick = onSeeAllClick,
        )

        // 2. Liste des dépenses
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(16.dp),
            shadowElevation = 2.dp
        ) {
            Column {
                if (recentExpenses.isEmpty()) {
                    Text(
                        text = "Aucune dépense ajoutée pour ce voyage.",
                        modifier = Modifier.padding(horizontal = 16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    recentExpenses.forEachIndexed { index, expense ->
                        TripExpenseItem(
                            expense = expense,
                            onClick = { onExpenseClick(expense) },
                            showDivider = index < recentExpenses.lastIndex
                        )
                    }
                }
            }
        }
    }
}