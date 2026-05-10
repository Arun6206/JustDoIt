package com.example.justdoit.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.justdoit.model.Task
import com.example.justdoit.ui.theme.ElectricBlue
import com.example.justdoit.ui.theme.FreshGreen
import androidx.compose.material.icons.filled.Edit

@Composable
fun TaskRow(
    task: Task,
    onToggleComplete: () -> Unit,
    onDecreaseDay: () -> Unit,
    onEdit: (Task) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(modifier = Modifier.weight(1f)) {

                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(6.dp))

                if (task.durationSeconds > 0) {
                    Text(
                        text = "⏱ ${formatTime(task.durationSeconds)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }

                if (task.totalDays > 0) {
                    Text(
                        text = "📅 ${task.remainingDays} days left",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }

            IconButton(
                onClick = onToggleComplete,
                enabled = !task.isCompleted
            ) {
                Icon(
                    imageVector = if (task.isCompleted)
                        Icons.Default.CheckCircle
                    else
                        Icons.Default.Add,
                    contentDescription = "Complete Task",
                    tint = if (task.isCompleted)
                        ElectricBlue
                    else
                        FreshGreen
                )
            }
            IconButton(
                onClick = {
                    onEdit(task)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit Task",
                    tint = FreshGreen
                )
            }
            IconButton(
                onClick = onDecreaseDay
            ) {
                Icon(
                    imageVector = Icons.Default.CalendarToday,
                    contentDescription = "Decrease Day"
                )
            }
        }
    }
}