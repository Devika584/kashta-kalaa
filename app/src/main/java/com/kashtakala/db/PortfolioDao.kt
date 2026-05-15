package com.kashtakala.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.kashtakala.model.PortfolioItem
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Portfolio entities
 */
@Dao
interface PortfolioDao {
    @Insert
    suspend fun insertPortfolioItem(item: PortfolioItem): Long

    @Update
    suspend fun updatePortfolioItem(item: PortfolioItem)

    @Delete
    suspend fun deletePortfolioItem(item: PortfolioItem)

    @Query("SELECT * FROM portfolio WHERE id = :id")
    suspend fun getPortfolioItemById(id: Int): PortfolioItem?

    @Query("SELECT * FROM portfolio")
    fun getAllPortfolioItems(): Flow<List<PortfolioItem>>

    @Query("SELECT * FROM portfolio ORDER BY createdAt DESC")
    fun getPortfolioItemsSortedByDate(): Flow<List<PortfolioItem>>

    @Query("DELETE FROM portfolio WHERE id = :id")
    suspend fun deletePortfolioItemById(id: Int)

    @Query("DELETE FROM portfolio")
    suspend fun deleteAllPortfolioItems()
}
