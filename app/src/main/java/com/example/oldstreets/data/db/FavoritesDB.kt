package com.example.oldstreets.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.oldstreets.data.db.dao.FavoriteDao
import com.example.oldstreets.data.db.entity.FavoriteEntity

@Database(entities = [FavoriteEntity::class], version = 2)
abstract class FavoritesDB: RoomDatabase() {

    abstract fun getDao(): FavoriteDao
}