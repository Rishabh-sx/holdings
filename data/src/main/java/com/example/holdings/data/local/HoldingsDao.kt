package com.example.holdings.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HoldingsDao {
    @Query("SELECT * FROM holdings ORDER BY symbol ASC")
    fun observeAll(): Flow<List<HoldingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<HoldingEntity>)

    @Query("DELETE FROM holdings")
    suspend fun clearAll()
}
