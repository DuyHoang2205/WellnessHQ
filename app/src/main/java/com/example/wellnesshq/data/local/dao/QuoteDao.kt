package com.example.wellnesshq.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.wellnesshq.data.local.entity.QuoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDao {
    @Query("SELECT * FROM quotes ORDER BY savedAt DESC")
    fun observeAll(): Flow<List<QuoteEntity>>

    @Insert
    suspend fun insertAll(items: List<QuoteEntity>)

    @Query("DELETE FROM quotes")
    suspend fun clear()
}
