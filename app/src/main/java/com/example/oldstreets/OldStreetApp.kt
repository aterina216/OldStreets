package com.example.oldstreets

import android.app.Application
import android.app.NotificationManager
import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.oldstreets.di.AppComponent
import com.example.oldstreets.di.DaggerAppComponent
import com.example.oldstreets.utils.NotificationHelper
import com.example.oldstreets.utils.PhotoCheckWorker
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class OldStreetApp: Application() {

    lateinit var appComponent: AppComponent

    @Inject
    lateinit var helper: NotificationHelper

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.builder().provideContext(this).build()
        val notificationManager = getSystemService(NOTIFICATION_SERVICE)
        as NotificationManager

        helper = NotificationHelper(
            context = this,
            notificationManager = notificationManager
        )
        helper.createNotificationChannel()
        schedulePhotoCheck()
    }

     private fun schedulePhotoCheck() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val request = PeriodicWorkRequestBuilder<PhotoCheckWorker>(
            1, TimeUnit.DAYS,
            1, TimeUnit.HOURS
        )
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this)
            .enqueueUniquePeriodicWork(
                "old_street_notification",
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
    }
}