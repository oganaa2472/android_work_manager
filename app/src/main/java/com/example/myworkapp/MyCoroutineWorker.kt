package com.example.myworkapp

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import kotlinx.coroutines.delay

class MyCoroutineWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {


    override suspend fun doWork(): Result {
        return try {
            // Simulate some background task
            val program = inputData.getString("program")
            val duration = inputData.getLong("duration", 1000) // Default to 1 second
            delay(duration)

            val message = when (program) {
                "MS" -> "Successfully in MS"
                else -> "Invalid Program"
            }
            val outputData = workDataOf("output_data" to message)
            Result.success(outputData)
        } catch (e: Exception) {
            Log.e("MyCoroutineWorker", "Error doing work", e)
            Result.failure()
        }
    }
}
