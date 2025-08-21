package com.example.holdings.data.di

import android.content.Context
import androidx.room.Room
import com.example.holdings.data.local.AppDb
import com.example.holdings.data.local.HoldingsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DbModule {
    @Provides @Singleton
    fun provideDb(@ApplicationContext ctx: Context): AppDb =
        Room.databaseBuilder(ctx, AppDb::class.java, "holdings.db").build()

    @Provides
    fun provideHoldingsDao(db: AppDb): HoldingsDao = db.holdingsDao()
}
