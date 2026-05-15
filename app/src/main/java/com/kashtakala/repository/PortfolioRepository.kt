package com.kashtakala.repository

import com.kashtakala.db.PortfolioDao
import com.kashtakala.model.PortfolioItem
import kotlinx.coroutines.flow.Flow

/**
 * Repository for Portfolio data operations
 */
class PortfolioRepository(private val portfolioDao: PortfolioDao) {

    fun getAllPortfolioItems(): Flow<List<PortfolioItem>> =
        portfolioDao.getAllPortfolioItems()

    fun getPortfolioItemsSortedByDate(): Flow<List<PortfolioItem>> =
        portfolioDao.getPortfolioItemsSortedByDate()

    suspend fun getPortfolioItemById(id: Int): PortfolioItem? =
        portfolioDao.getPortfolioItemById(id)

    suspend fun insertPortfolioItem(item: PortfolioItem): Long =
        portfolioDao.insertPortfolioItem(item)

    suspend fun updatePortfolioItem(item: PortfolioItem) =
        portfolioDao.updatePortfolioItem(item)

    suspend fun deletePortfolioItem(item: PortfolioItem) =
        portfolioDao.deletePortfolioItem(item)

    suspend fun deletePortfolioItemById(id: Int) =
        portfolioDao.deletePortfolioItemById(id)

    suspend fun deleteAllPortfolioItems() =
        portfolioDao.deleteAllPortfolioItems()
}
