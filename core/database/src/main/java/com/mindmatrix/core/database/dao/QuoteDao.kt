package com.mindmatrix.core.database.dao

import androidx.room.*
import com.mindmatrix.core.database.entity.QuoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDao {

    @Query("SELECT * FROM furniture_quotes ORDER BY createdAt DESC")
    fun getAllQuotes(): Flow<List<QuoteEntity>>

    @Query("SELECT * FROM furniture_quotes WHERE id = :id")
    suspend fun getQuoteById(id: Int): QuoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuote(quote: QuoteEntity): Long

    @Update
    suspend fun updateQuote(quote: QuoteEntity)

    @Delete
    suspend fun deleteQuote(quote: QuoteEntity)

    @Query("SELECT * FROM furniture_quotes WHERE isSynced = 0")
    suspend fun getUnsyncedQuotes(): List<QuoteEntity>

    @Query("UPDATE furniture_quotes SET isSynced = 1 WHERE id = :id")
    suspend fun markAsSynced(id: Int)

    @Query("SELECT COUNT(*) FROM furniture_quotes")
    fun getQuoteCount(): Flow<Int>
}
