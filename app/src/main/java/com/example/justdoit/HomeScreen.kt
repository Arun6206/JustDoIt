package com.example.justdoit.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.justdoit.navigation.Screen
import com.example.justdoit.ui.theme.DeepElectricBlue
import com.example.justdoit.viewmodel.TaskViewModel
import androidx.compose.foundation.lazy.items

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    taskViewModel: TaskViewModel
) {

    val tasks = taskViewModel.tasks

    Scaffold(

        topBar = {

            TopAppBar(
                title = {
                    Text(
                        "JustDoit",
                        color = Color.White,
                        style = MaterialTheme.typography.headlineSmall
                    )
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepElectricBlue
                ),

                actions = {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .clickable {
                                navController.navigate(Screen.Streak.route)
                            }
                    ) {

                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Streak",
                            tint = Color(0xFFFF9800)
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = "5",
                            color = Color.White
                        )
                    }
                }
            )
        },

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = true,
                    onClick = { navController.navigate(Screen.Home.route) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(Screen.Task.route) },
                    icon = { Icon(Icons.Default.List, contentDescription = "Task") },
                    label = { Text("Task") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(Screen.Timer.route) },
                    icon = { Icon(Icons.Default.Timer, contentDescription = "Timer") },
                    label = { Text("Focus") }
                )
            }
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            items(tasks) { task ->

                TaskRow(
                    task = task,
                    onToggleComplete = {
                        taskViewModel.completeTask(task)
                    },
                    onDecreaseDay = {
                        taskViewModel.decreaseDay(task)
                    },
                    onEdit = { selectedTask ->
                        navController.navigate("editTask/${selectedTask.id}")
                    }
                )
            }
        }
    }
}