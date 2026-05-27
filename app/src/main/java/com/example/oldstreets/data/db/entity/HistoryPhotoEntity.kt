package com.example.oldstreets.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "history_photos")
class HistoryPhotoEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val imageUrl: String,
    val year: Int?,
    var watchAt: Long? = System.currentTimeMillis()
)
