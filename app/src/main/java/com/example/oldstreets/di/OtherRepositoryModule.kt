package com.example.oldstreets.di

import com.example.oldstreets.data.db.dao.FavoriteDao
import com.example.oldstreets.data.db.dao.HistoryDao
import com.example.oldstreets.data.repository.FavoriteRepository
import com.example.oldstreets.data.repository.HistoryRepository
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class OtherRepositoryModule {

    @Provides
    @Singleton
    fun provideHistoryRepository(dao: HistoryDao): HistoryRepository {
        return HistoryRepository(dao)
    }

    @Provides
    @Singleton
    fun provideFavoriteRepository(dao: FavoriteDao): FavoriteRepository {
        return FavoriteRepository(dao)
    }
}