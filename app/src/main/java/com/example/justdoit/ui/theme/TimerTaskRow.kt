package com.example.justdoit.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.justdoit.model.Task
import com.example.justdoit.ui.formatTime

@Composable
fun TimerTaskRow(
    task: Task,
    onStartClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {

                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "⏱ ${formatTime(task.durationSeconds)}",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                onClick = onStartClick
            ) {
                Text("Start")
            }
        }
    }
}