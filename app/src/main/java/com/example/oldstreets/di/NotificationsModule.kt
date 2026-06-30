package com.example.oldstreets.di

import android.app.NotificationManager
import android.content.Context
import com.example.oldstreets.utils.NotificationHelper
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class NotificationsModule {

    @Provides
    @Singleton
    fun provideNotificationManager(context: Context): NotificationManager {
        return context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    }

    @Provides
    @Singleton
    fun provideNotificationHelper(context: Context, manager: NotificationManager): NotificationHelper {
        return NotificationHelper(context, manager)
    }
}