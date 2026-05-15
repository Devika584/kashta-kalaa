package com.kashtakala.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.kashtakala.model.Quote
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Quote entities
 */
@Dao
interface QuoteDao {
    @Insert
    suspend fun insertQuote(quote: Quote): Long

    @Update
    suspend fun updateQuote(quote: Quote)

    @Delete
    suspend fun deleteQuote(quote: Quote)

    @Query("SELECT * FROM quotes WHERE id = :id")
    suspend fun getQuoteById(id: Int): Quote?

    @Query("SELECT * FROM quotes")
    fun getAllQuotes(): Flow<List<Quote>>

    @Query("SELECT * FROM quotes WHERE customerName = :customerName")
    fun getQuotesByCustomer(customerName: String): Flow<List<Quote>>

    @Query("SELECT * FROM quotes WHERE furnitureType = :furnitureType")
    fun getQuotesByFurnitureType(furnitureType: String): Flow<List<Quote>>

    @Query("SELECT * FROM quotes ORDER BY createdAt DESC")
    fun getQuotesSortedByDate(): Flow<List<Quote>>

    @Query("DELETE FROM quotes WHERE id = :id")
    suspend fun deleteQuoteById(id: Int)

    @Query("DELETE FROM quotes")
    suspend fun deleteAllQuotes()
}
