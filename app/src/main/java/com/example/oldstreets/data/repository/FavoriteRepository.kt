package com.example.oldstreets.data.repository

import com.example.oldstreets.data.db.dao.FavoriteDao
import com.example.oldstreets.data.mapper.Mapper.toDomain
import com.example.oldstreets.domain.mapper.Mapper.toFavoriteEntity
import com.example.oldstreets.domain.mapper.Mapper.toHistoricalEntity
import com.example.oldstreets.domain.model.HistoricalPhoto

class FavoriteRepository(private val dao: FavoriteDao) {

    suspend fun insertPhoto(historyPhoto: HistoricalPhoto) {
        return dao.insertFavoritePhoto(historyPhoto.toFavoriteEntity())
    }

    suspend fun deleteFavoritePhoto(id: Int) {
        return dao.deleteFavorite(id)
    }

    suspend fun getAllFavoritesPhoto(): List<HistoricalPhoto> {
        return dao.getAllFavoritesPhoto().map {
            photo ->
            photo.toDomain()
        }
    }
}