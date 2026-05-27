package com.example.oldstreets.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.oldstreets.data.db.entity.HistoryPhotoEntity

@Dao
interface HistoryDao {

    @Query("SELECT * FROM history_photos ORDER BY watchAt DESC")
    suspend fun getAll(): List<HistoryPhotoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhoto(photo: HistoryPhotoEntity)

    @Query("DELETE FROM history_photos")
    suspend fun clearAll()

    @Query("DELETE FROM history_photos WHERE id = :id")
    suspend fun deletePhotoFromId(id: Int)

}