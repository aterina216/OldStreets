package com.example.oldstreets.data.mapper

import com.example.oldstreets.data.db.entity.FavoriteEntity
import com.example.oldstreets.data.db.entity.HistoryPhotoEntity
import com.example.oldstreets.domain.model.HistoricalPhoto

object Mapper {

    fun HistoryPhotoEntity.toDomain(): HistoricalPhoto {
        return HistoricalPhoto(
            id = id,
            title = title,
            imageUrl = imageUrl,
            year = year
        )
    }

    fun FavoriteEntity.toDomain(): HistoricalPhoto {
        return HistoricalPhoto(
            id = id,
            title = title,
            imageUrl = imageUrl,
            year = year
        )
    }
}