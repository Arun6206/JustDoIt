package com.example.justdoit.model


data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val durationSeconds: Int = 0,
    val totalDays: Int = 0,
    val remainingDays: Int = 0,
    val isCompleted: Boolean = false,
    val isTimerFinished: Boolean = false
)