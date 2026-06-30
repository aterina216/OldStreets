package com.example.oldstreets.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.oldstreets.MainActivity
import com.example.oldstreets.R
import com.example.oldstreets.data.datastore.PreferencesKeys
import com.example.oldstreets.data.datastore.datastore.dataStore
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first

class NotificationHelper(
    private val context: Context,
    private val notificationManager: NotificationManager
) {
    companion object {
        const val CHANNEL_ID = "oldstreets_general"
    }

    fun createNotificationChannel() {
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Общие уведомления",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Уведомления о новых фотографиях и напоминаниях"
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    suspend fun showNotification(title: String, message: String) {

        val enabled = context.dataStore.data.first()[PreferencesKeys.NOTIFICATIONS_ENABLED] ?: true
        if (!enabled) return

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pandingIntent = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.retro)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pandingIntent)
            .setAutoCancel(true)
            .build()
        
        notificationManager.notify(System.currentTimeMillis().toInt(), notification)
    }
}