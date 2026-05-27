package com.example.oldstreets.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.oldstreets.data.db.dao.HistoryDao
import com.example.oldstreets.data.db.entity.HistoryPhotoEntity

@Database(entities = [HistoryPhotoEntity::class], version = 1)
abstract class HistoryPhotoDB: RoomDatabase() {

    abstract fun historyDao(): HistoryDao
}