package com.kashtakala.repository

import com.kashtakala.db.DesignDao
import com.kashtakala.model.Design
import kotlinx.coroutines.flow.Flow

/**
 * Repository for Design data operations
 */
class DesignRepository(private val designDao: DesignDao) {

    fun getAllDesigns(): Flow<List<Design>> = designDao.getAllDesigns()

    fun getDesignsByCategory(category: String): Flow<List<Design>> =
        designDao.getDesignsByCategory(category)

    fun getFavoriteDesigns(): Flow<List<Design>> = designDao.getFavoriteDesigns()

    suspend fun getDesignById(id: Int): Design? = designDao.getDesignById(id)

    suspend fun insertDesign(design: Design): Long = designDao.insertDesign(design)

    suspend fun updateDesign(design: Design) = designDao.updateDesign(design)

    suspend fun deleteDesign(design: Design) = designDao.deleteDesign(design)

    suspend fun updateFavoriteStatus(id: Int, isFavorite: Boolean) =
        designDao.updateFavoriteStatus(id, isFavorite)

    suspend fun deleteAllDesigns() = designDao.deleteAllDesigns()
}
