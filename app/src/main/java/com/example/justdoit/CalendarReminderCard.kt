package com.example.justdoit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.justdoit.ui.theme.FreshGreen
import androidx.compose.material3.*
import androidx.compose.runtime.*

@Composable
fun CalendarReminderCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "📆 Set Reminder",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Plan your next productive day",
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { /* open date picker later */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Reminder")
            }
        }
    }
}
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun RealMonthCalendar(
    streakDays: Int,
    reminderDates: Set<java.time.LocalDate>
) {

    val today = java.time.LocalDate.now()
    val daysInMonth = today.lengthOfMonth()
    val firstDayOfMonth = today.withDayOfMonth(1).dayOfWeek.value % 7

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = today.month.name.lowercase()
                    .replaceFirstChar { it.uppercase() } + " ${today.year}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(firstDayOfMonth) {
                    Box(modifier = Modifier.size(36.dp))
                }

                items(daysInMonth) { index ->
                    val day = index + 1
                    val date = today.withDayOfMonth(day)

                    val hasReminder = reminderDates.contains(date)
                    val isCompleted = day <= streakDays

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {

                        Surface(
                            shape = CircleShape,
                            color = if (isCompleted) FreshGreen else Color.Transparent,
                            border = BorderStroke(1.dp, FreshGreen),
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = day.toString(),
                                    color = if (isCompleted) Color.White else FreshGreen,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        // dot dikhyenge  jaha pe reminder add hoga
                        if (hasReminder) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .background(Color.Red, CircleShape)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddReminderCardWithPicker(
    onReminderAdded: (java.time.LocalDate) -> Unit
) {

    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf<java.time.LocalDate?>(null) }
    var reminderText by remember { mutableStateOf("") }

    val datePickerState = rememberDatePickerState()

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        selectedDate = java.time.Instant.ofEpochMilli(it)
                            .atZone(java.time.ZoneId.systemDefault())
                            .toLocalDate()
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text("📆 Add Reminder", style = MaterialTheme.typography.titleMedium)

            selectedDate?.let {
                Text(
                    text = "Selected: $it",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            OutlinedTextField(
                value = reminderText,
                onValueChange = { reminderText = it },
                label = { Text("Reminder note") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { showDatePicker = true },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Select Date")
                }

                Spacer(modifier = Modifier.width(12.dp))

                Button(
                    onClick = {
                        selectedDate?.let {
                            onReminderAdded(it) // ✅ SAVE REMINDER
                            reminderText = ""
                            selectedDate = null
                        }
                    },
                    enabled = selectedDate != null && reminderText.isNotBlank(),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Set Reminder")
                }
            }
        }
    }
}

