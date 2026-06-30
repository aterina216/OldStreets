package com.example.oldstreets.di

import android.content.Context
import com.example.oldstreets.MainActivity
import com.example.oldstreets.OldStreetApp
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Component(
    modules = [NetworkModule::class, RepositoryModule::class, ViewmodelFactoryModule::class,
        PhotoRepoModule::class, PhotoDataSourceModule::class, DatabaseModule::class, OtherRepositoryModule::class,
        DataStoreModule::class, NotificationsModule::class]
)
@Singleton
interface AppComponent {
    fun inject(app: OldStreetApp)
    fun inject(activity: MainActivity)

    @Component.Builder
    interface Builder {
        @BindsInstance
        fun provideContext(context: Context): Builder
        fun build(): AppComponent
    }
}