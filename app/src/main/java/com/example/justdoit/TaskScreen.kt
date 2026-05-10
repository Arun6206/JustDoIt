package com.example.justdoit.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.justdoit.model.Task
import com.example.justdoit.ui.theme.*
import com.example.justdoit.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(
    navController: NavController,
    taskViewModel: TaskViewModel
) {

    var taskTitle by remember { mutableStateOf("") }
    var taskDesc by remember { mutableStateOf("") }
    var taskDays by remember { mutableStateOf("") }

    var showTimePicker by remember { mutableStateOf(false) }

    var selectedHour by remember { mutableStateOf(0) }
    var selectedMinute by remember { mutableStateOf(0) }

    val timePickerState = rememberTimePickerState(
        initialHour = 0,
        initialMinute = 0,
        is24Hour = true
    )

    Scaffold(
        containerColor = DarkBackground,

        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = PremiumWhite
                        )
                    }
                },
                title = {
                    Text(
                        text = "Add Task",
                        color = PremiumWhite
                    )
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
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            OutlinedTextField(
                value = taskTitle,
                onValueChange = { taskTitle = it },
                label = { Text("Task Title") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = taskDesc,
                onValueChange = { taskDesc = it },
                label = { Text("Task Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                OutlinedTextField(
                    value = taskDays,
                    onValueChange = { taskDays = it },
                    label = { Text("Days") },
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    onClick = { showTimePicker = true }
                ) {
                    Text(
                        if (selectedHour == 0 && selectedMinute == 0)
                            "Set Time"
                        else
                            "$selectedHour hr $selectedMinute min"
                    )
                }
            }

            if (showTimePicker) {

                AlertDialog(
                    onDismissRequest = { showTimePicker = false },

                    confirmButton = {

                        TextButton(
                            onClick = {
                                selectedHour = timePickerState.hour
                                selectedMinute = timePickerState.minute
                                showTimePicker = false
                            }
                        ) {
                            Text("OK")
                        }
                    },

                    dismissButton = {

                        TextButton(
                            onClick = { showTimePicker = false }
                        ) {
                            Text("Cancel")
                        }
                    },

                    text = {
                        TimePicker(state = timePickerState)
                    }
                )
            }

            Button(
                onClick = {

                    if (taskTitle.isNotBlank()) {

                        val seconds =
                            selectedHour * 3600 + selectedMinute * 60

                        val days =
                            taskDays.toIntOrNull() ?: 0

                        taskViewModel.addTask(
                            title = taskTitle,
                            description = taskDesc,
                            durationSeconds = seconds,
                            days = days
                        )

                        taskTitle = ""
                        taskDesc = ""
                        taskDays = ""
                        selectedHour = 0
                        selectedMinute = 0
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Add Task")
            }

            Divider(color = MutedGray)

            Text(
                text = "Current Tasks",
                color = PremiumWhite
            )

            LazyColumn {

                items(taskViewModel.tasks) { task ->

                    TaskItem(task)
                }
            }
        }
    }
}

@Composable
fun TaskItem(task: Task) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),

        colors = CardDefaults.cardColors(
            containerColor = DarkSurface
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = task.title,
                color = PremiumWhite
            )

            if (task.description.isNotBlank()) {

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = task.description,
                    color = MutedGray
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "⏱ ${formatTime(task.durationSeconds)}",
                color = MutedGray
            )

            if (task.totalDays > 0) {

                Text(
                    text = "📅 ${task.remainingDays} days left",
                    color = MutedGray
                )
            }
        }
    }
}