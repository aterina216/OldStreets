package com.example.oldstreets.utils

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.oldstreets.OldStreetApp

class PhotoCheckWorker(
    context: Context,
    params: WorkerParameters
): CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        return try {
            val app = applicationContext as OldStreetApp
            val helper = app.helper

            helper.showNotification(
                title = "OldStreets",
                message = "Взгляните на исторические фото вашего района"
            )
            Result.success()
        }
        catch (e: Exception) {
            Log.e("Worker", "Ошибка", e)
            Result.retry()
        }
    }
}