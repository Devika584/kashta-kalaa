package com.kashtakala.repository

import com.kashtakala.db.QuoteDao
import com.kashtakala.model.Quote
import kotlinx.coroutines.flow.Flow

/**
 * Repository for Quote data operations
 */
class QuoteRepository(private val quoteDao: QuoteDao) {

    fun getAllQuotes(): Flow<List<Quote>> = quoteDao.getAllQuotes()

    fun getQuotesSortedByDate(): Flow<List<Quote>> = quoteDao.getQuotesSortedByDate()

    fun getQuotesByCustomer(customerName: String): Flow<List<Quote>> =
        quoteDao.getQuotesByCustomer(customerName)

    fun getQuotesByFurnitureType(furnitureType: String): Flow<List<Quote>> =
        quoteDao.getQuotesByFurnitureType(furnitureType)

    suspend fun getQuoteById(id: Int): Quote? = quoteDao.getQuoteById(id)

    suspend fun insertQuote(quote: Quote): Long = quoteDao.insertQuote(quote)

    suspend fun updateQuote(quote: Quote) = quoteDao.updateQuote(quote)

    suspend fun deleteQuote(quote: Quote) = quoteDao.deleteQuote(quote)

    suspend fun deleteQuoteById(id: Int) = quoteDao.deleteQuoteById(id)

    suspend fun deleteAllQuotes() = quoteDao.deleteAllQuotes()
}
