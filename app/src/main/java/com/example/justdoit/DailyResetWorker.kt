package com.example.justdoit.worker

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class DailyResetWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {

        // Future: reduce task days from database

        return Result.success()
    }
}