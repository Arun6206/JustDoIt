package com.example.justdoit.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.justdoit.viewmodel.TaskViewModel
import com.example.justdoit.viewmodel.TimerViewModel
import com.example.justdoit.model.Task
import com.example.justdoit.ui.theme.FreshGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(
    navController: NavController,
    taskViewModel: TaskViewModel
) {

    val timerViewModel: TimerViewModel = viewModel()

    var selectedTask by remember { mutableStateOf<Task?>(null) }

    Scaffold(
        containerColor = Color(0xFF0B1D3A),

        topBar = {
            TopAppBar(
                title = { Text("Focus Timer", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0B1D3A)
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            val totalSeconds = selectedTask?.durationSeconds ?: 1

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    CircularTimer(
                        totalSeconds = totalSeconds,
                        remainingSeconds = timerViewModel.remainingSeconds.value
                    )

                    LinearProgressIndicator(
                        progress = 1f - (timerViewModel.remainingSeconds.value.toFloat() / totalSeconds),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        color = FreshGreen
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    onClick = {
                        selectedTask?.let {
                            timerViewModel.startTimer(it.durationSeconds)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2ECC71)
                    )
                ) {
                    Text("Start")
                }

                Button(
                    onClick = { timerViewModel.stopTimer() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text("Stop")
                }

                Button(
                    onClick = {
                        selectedTask?.let {
                            timerViewModel.resetTimer(it.durationSeconds)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF8C00)
                    )
                ) {
                    Text("Restart")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn {

                items(
                    taskViewModel.tasks.filter { it.durationSeconds > 0 }
                ) { task ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {

                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Column {

                                Text(task.title)

                                Text("⏱ ${formatTime(task.durationSeconds)}")
                            }

                            Button(
                                onClick = {
                                    selectedTask = task
                                    timerViewModel.resetTimer(task.durationSeconds)
                                }
                            ) {
                                Text("Select")
                            }
                        }
                    }
                }
            }
        }
    }
}
fun formatTime(seconds: Int): String {

    val hrs = seconds / 3600
    val min = (seconds % 3600) / 60
    val sec = seconds % 60

    return "%02d:%02d:%02d".format(hrs, min, sec)
}