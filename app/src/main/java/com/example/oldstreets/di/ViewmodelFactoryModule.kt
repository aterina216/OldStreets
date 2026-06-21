package com.example.oldstreets.di

import com.example.oldstreets.data.repository.FavoriteRepository
import com.example.oldstreets.data.repository.HistoryRepository
import com.example.oldstreets.data.repository.SettingsRepository
import com.example.oldstreets.domain.repository.AddressRepository
import com.example.oldstreets.domain.repository.PhotoRepository
import com.example.oldstreets.ui.viewmodel.FavoriteViewModelFactory
import com.example.oldstreets.ui.viewmodel.HistoryViewModelFactory
import com.example.oldstreets.ui.viewmodel.MainViewmodelFactory
import com.example.oldstreets.ui.viewmodel.SettingsViewModelFactory
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class ViewmodelFactoryModule {

    @Provides
    @Singleton
    fun provideViewmodelFactory(repo: AddressRepository, photoRepository: PhotoRepository,
                                historyRepository: HistoryRepository,
                                favoriteRepository: FavoriteRepository): MainViewmodelFactory {
        return MainViewmodelFactory(repo, photoRepository, historyRepository, favoriteRepository)
    }

    @Provides
    @Singleton
    fun provideHistoryViewModelFactory(repository: HistoryRepository): HistoryViewModelFactory {
        return HistoryViewModelFactory(repository)
    }

    @Provides
    @Singleton
    fun provideFavoriteViewModelFactory(repository: FavoriteRepository): FavoriteViewModelFactory {
        return FavoriteViewModelFactory(repository)
    }

    @Provides
    @Singleton
    fun provideSettingsFactory(repository: SettingsRepository): SettingsViewModelFactory {
        return SettingsViewModelFactory(repository)
    }
}