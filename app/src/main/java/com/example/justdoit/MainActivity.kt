package com.example.justdoit

import androidx.work.*
import java.util.concurrent.TimeUnit
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.justdoit.navigation.Screen
import com.example.justdoit.ui.*
import com.example.justdoit.ui.theme.JustDoitTheme
import com.example.justdoit.viewmodel.TaskViewModel
import com.example.justdoit.worker.DailyResetWorker


class MainActivity : ComponentActivity() {

    fun calculateInitialDelay(): Long {

        val now = java.time.LocalDateTime.now()
        val midnight = now.toLocalDate().plusDays(1).atStartOfDay()

        return java.time.Duration.between(now, midnight).toMillis()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val delay = calculateInitialDelay()

        val dailyWorkRequest =
            PeriodicWorkRequestBuilder<DailyResetWorker>(
                24,
                TimeUnit.HOURS
            )
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .build()

        WorkManager.getInstance(applicationContext)
            .enqueueUniquePeriodicWork(
                "daily_task_reset",
                ExistingPeriodicWorkPolicy.KEEP,
                dailyWorkRequest
            )


        setContent {

            val navController = rememberNavController()

            // 🔥 CREATE VIEWMODEL HERE
            val taskViewModel: TaskViewModel = viewModel()


            JustDoitTheme {

                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {

                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route
                    ) {

                        composable(Screen.Home.route) {
                            HomeScreen(navController, taskViewModel)
                        }

                        composable(Screen.Task.route) {
                            TaskScreen(navController, taskViewModel)
                        }

                        composable(Screen.Streak.route) {
                            StreakScreen(navController)
                        }

                        composable(Screen.Timer.route) {
                            TimerScreen(navController, taskViewModel)
                        }
                        composable("editTask/{taskId}") { backStackEntry ->

                            val taskId = backStackEntry.arguments?.getString("taskId")?.toInt() ?: 0

                            EditTaskScreen(
                                navController = navController,
                                taskId = taskId,
                                taskViewModel = taskViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}