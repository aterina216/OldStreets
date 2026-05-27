package com.example.oldstreets.di

import com.example.oldstreets.data.repository.HistoryRepository
import com.example.oldstreets.domain.repository.AddressRepository
import com.example.oldstreets.domain.repository.PhotoRepository
import com.example.oldstreets.ui.viewmodel.HistoryViewModelFactory
import com.example.oldstreets.ui.viewmodel.MainViewmodelFactory
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class ViewmodelFactoryModule {

    @Provides
    @Singleton
    fun provideViewmodelFactory(repo: AddressRepository, photoRepository: PhotoRepository,
                                historyRepository: HistoryRepository): MainViewmodelFactory {
        return MainViewmodelFactory(repo, photoRepository, historyRepository)
    }

    @Provides
    @Singleton
    fun provideHistoryViewModelFactory(repository: HistoryRepository): HistoryViewModelFactory {
        return HistoryViewModelFactory(repository)
    }
}