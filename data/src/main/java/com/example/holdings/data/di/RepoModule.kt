package com.example.holdings.data.di

import com.example.holdings.data.local.HoldingsDao
import com.example.holdings.data.remote.HoldingsApi
import com.example.holdings.data.repo.HoldingsRepositoryImpl
import com.example.holdings.domain.repo.HoldingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepoModule {
    @Provides @Singleton
    fun provideHoldingsRepository(api: HoldingsApi, dao: HoldingsDao): HoldingsRepository =
        HoldingsRepositoryImpl(api, dao, Dispatchers.IO)
}
