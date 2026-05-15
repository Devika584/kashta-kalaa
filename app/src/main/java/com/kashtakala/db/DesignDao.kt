package com.kashtakala.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.kashtakala.model.Design
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Design entities
 */
@Dao
interface DesignDao {
    @Insert
    suspend fun insertDesign(design: Design): Long

    @Update
    suspend fun updateDesign(design: Design)

    @Delete
    suspend fun deleteDesign(design: Design)

    @Query("SELECT * FROM designs WHERE id = :id")
    suspend fun getDesignById(id: Int): Design?

    @Query("SELECT * FROM designs")
    fun getAllDesigns(): Flow<List<Design>>

    @Query("SELECT * FROM designs WHERE category = :category")
    fun getDesignsByCategory(category: String): Flow<List<Design>>

    @Query("SELECT * FROM designs WHERE isFavorite = 1")
    fun getFavoriteDesigns(): Flow<List<Design>>

    @Query("UPDATE designs SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavoriteStatus(id: Int, isFavorite: Boolean)

    @Query("DELETE FROM designs")
    suspend fun deleteAllDesigns()
}
