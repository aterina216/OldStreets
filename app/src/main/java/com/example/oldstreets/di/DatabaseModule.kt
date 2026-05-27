package com.example.oldstreets.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.oldstreets.data.db.HistoryPhotoDB
import com.example.oldstreets.data.db.dao.HistoryDao
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDB(context: Context): HistoryPhotoDB {
        return Room.databaseBuilder(
            context,
            HistoryPhotoDB::class.java,
            "history_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideDao(db: HistoryPhotoDB): HistoryDao {
        return db.historyDao()
    }
}