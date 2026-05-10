package com.example.justdoit.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class TimerViewModel : ViewModel() {

    var remainingSeconds = mutableStateOf(0)
    var isRunning = mutableStateOf(false)

    fun startTimer(seconds: Int) {

        if (remainingSeconds.value == 0) {
            remainingSeconds.value = seconds
        }

        isRunning.value = true

        viewModelScope.launch {

            while (isRunning.value && remainingSeconds.value > 0) {
                delay(1000)
                remainingSeconds.value--
            }

            isRunning.value = false
        }
    }

    fun stopTimer() {
        isRunning.value = false
    }

    fun resetTimer(seconds: Int) {
        remainingSeconds.value = seconds
        isRunning.value = false
    }
}