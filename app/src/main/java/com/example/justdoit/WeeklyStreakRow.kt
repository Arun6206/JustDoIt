package com.example.justdoit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.justdoit.ui.theme.ElectricBlue
import com.example.justdoit.ui.theme.FreshGreen

@Composable
fun CurrentWeekSection(streakDays: Int) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFA2EA70)
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "This Week",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            CurrentWeekRow(streakDays)
        }
    }
}

@Composable
fun CurrentWeekRow(streakDays: Int) {

    val days = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
    val completedInWeek = streakDays % 7
        .let { if (it == 0 && streakDays > 0) 7 else it }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        days.forEachIndexed { index, day ->
            val isCompleted = index < completedInWeek

            Surface(
                shape = CircleShape,
                color = if (isCompleted) ElectricBlue else Color.Transparent,
                border = BorderStroke(1.dp, ElectricBlue),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = day,
                        color = if (isCompleted) Color.White else ElectricBlue,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
fun MonthStreakView(streakDays: Int) {

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

        (1..31).chunked(7).forEach { week ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                week.forEach { day ->
                    val isCompleted = day <= streakDays

                    Surface(
                        shape = CircleShape,
                        color = if (isCompleted) FreshGreen else Color.Transparent,
                        border = BorderStroke(1.dp, FreshGreen),
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = day.toString(),
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isCompleted) Color.White else FreshGreen
                            )
                        }
                    }
                }
            }
        }
    }
}
