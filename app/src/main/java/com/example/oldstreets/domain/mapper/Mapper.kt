package com.example.oldstreets.domain.mapper

import com.example.oldstreets.data.db.entity.FavoriteEntity
import com.example.oldstreets.data.db.entity.HistoryPhotoEntity
import com.example.oldstreets.domain.model.HistoricalPhoto

object Mapper {

    fun HistoricalPhoto.toHistoricalEntity(): HistoryPhotoEntity {
        return HistoryPhotoEntity(
            id = id,
            title = title,
            imageUrl = imageUrl,
            year = year
        )
    }

    fun HistoricalPhoto.toFavoriteEntity(): FavoriteEntity {
        return FavoriteEntity(
            id = id,
            title = title,
            imageUrl = imageUrl,
            year = year
        )
    }
}