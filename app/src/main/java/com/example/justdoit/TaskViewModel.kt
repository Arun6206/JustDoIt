package com.example.justdoit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf
import com.example.justdoit.model.Task

class TaskViewModel : ViewModel() {

    val tasks = mutableStateListOf<Task>()

    fun addTask(
        title: String,
        description: String,
        durationSeconds: Int,
        days: Int
    ) {

        tasks.add(
            Task(
                id = tasks.size + 1,
                title = title,
                description = description,
                durationSeconds = durationSeconds,
                totalDays = days,
                remainingDays = days
            )
        )
    }

    fun completeTask(task: Task) {

        val index = tasks.indexOf(task)

        if (index != -1) {
            tasks[index] = task.copy(isCompleted = true)
        }
    }

    fun finishTimer(task: Task) {

        val index = tasks.indexOf(task)

        if (index != -1) {

            tasks[index] = task.copy(
                isTimerFinished = true,
                isCompleted = true
            )
        }
    }
    fun updateTask(
        task: Task,
        newTitle: String,
        newDesc: String,
        newDuration: Int,
        newDays: Int
    ) {

        val index = tasks.indexOf(task)

        if (index != -1) {

            tasks[index] = task.copy(
                title = newTitle,
                description = newDesc,
                durationSeconds = newDuration,
                totalDays = newDays,
                remainingDays = newDays
            )
        }
    }
    fun decreaseDay(task: Task) {

        val index = tasks.indexOf(task)

        if (index != -1 && task.remainingDays > 0) {

            tasks[index] = task.copy(
                remainingDays = task.remainingDays - 1
            )
        }
    }
    fun reduceDaysForAllTasks() {

        tasks.replaceAll { task ->

            if (task.remainingDays > 0) {

                task.copy(
                    remainingDays = task.remainingDays - 1
                )

            } else task
        }
    }
}