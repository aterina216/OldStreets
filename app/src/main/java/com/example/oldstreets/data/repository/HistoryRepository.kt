package com.example.oldstreets.data.repository

import com.example.oldstreets.data.db.dao.HistoryDao
import com.example.oldstreets.data.db.entity.HistoryPhotoEntity
import com.example.oldstreets.data.mapper.Mapper.toDomain
import com.example.oldstreets.domain.mapper.Mapper.toHistoricalEntity
import com.example.oldstreets.domain.model.HistoricalPhoto

class HistoryRepository(private val dao: HistoryDao) {

    suspend fun insertPhoto(historyPhoto: HistoricalPhoto) {
        return dao.insertPhoto(historyPhoto.toHistoricalEntity())
    }

    suspend fun deletePhotoWhereId(id: Int) {
        return dao.deletePhotoFromId(id)
    }

    suspend fun clearAll() {
        return dao.clearAll()
    }

    suspend fun getAll(): List<HistoricalPhoto> {
        return dao.getAll().map {
            photoEntity ->
            photoEntity.toDomain()
        }
    }
}