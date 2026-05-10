package com.example.justdoit.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.justdoit.viewmodel.TaskViewModel
import com.example.justdoit.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTaskScreen(
    navController: NavController,
    taskId: Int,
    taskViewModel: TaskViewModel
) {

    val task = taskViewModel.tasks.find { it.id == taskId }

    var title by remember { mutableStateOf(task?.title ?: "") }
    var desc by remember { mutableStateOf(task?.description ?: "") }

    var hours by remember { mutableStateOf((task?.durationSeconds ?: 0) / 3600) }
    var minutes by remember { mutableStateOf(((task?.durationSeconds ?: 0) % 3600) / 60) }

    var days by remember { mutableStateOf(task?.totalDays ?: 0) }

    Scaffold(

        containerColor = DarkBackground,

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Edit Task",
                        color = PremiumWhite
                    )
                },

                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = PremiumWhite
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepElectricBlue
                )
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = DarkSurface
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Task Title") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = desc,
                        onValueChange = { desc = it },
                        label = { Text("Task Description") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Duration",
                        color = PremiumWhite,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        OutlinedTextField(
                            value = hours.toString(),
                            onValueChange = { hours = it.toIntOrNull() ?: 0 },
                            label = { Text("Hours") },
                            modifier = Modifier.width(120.dp)
                        )

                        OutlinedTextField(
                            value = minutes.toString(),
                            onValueChange = { minutes = it.toIntOrNull() ?: 0 },
                            label = { Text("Minutes") },
                            modifier = Modifier.width(120.dp)
                        )
                    }

                    OutlinedTextField(
                        value = days.toString(),
                        onValueChange = { days = it.toIntOrNull() ?: 0 },
                        label = { Text("Days") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Button(
                onClick = {

                    val duration = hours * 3600 + minutes * 60

                    task?.let {

                        taskViewModel.updateTask(
                            task = it,
                            newTitle = title,
                            newDesc = desc,
                            newDuration = duration,
                            newDays = days
                        )

                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Changes")
            }
        }
    }
}