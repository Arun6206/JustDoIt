package com.example.justdoit.streak

import java.time.LocalDate

data class Streak(
    val currentStreak: Int = 0,
    val lastCompletedDate: LocalDate? = null
)
