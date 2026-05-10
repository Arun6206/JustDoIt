package com.example.justdoit.navigation

sealed class Screen(val route: String) {

    object Home : Screen("home")
    object Task : Screen("task")
    object Timer : Screen("timer")
    object Streak : Screen("streak")
    object EditTask : Screen("editTask/{taskId}")
}

