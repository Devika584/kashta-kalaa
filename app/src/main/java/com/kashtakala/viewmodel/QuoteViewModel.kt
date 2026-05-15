package com.kashtakala.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kashtakala.model.Quote
import com.kashtakala.repository.QuoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/**
 * ViewModel for Price Quotes
 */
class QuoteViewModel(private val repository: QuoteRepository) : ViewModel() {

    val allQuotes: Flow<List<Quote>> = repository.getAllQuotes()
    val quotesSortedByDate: Flow<List<Quote>> = repository.getQuotesSortedByDate()

    fun getQuotesByCustomer(customerName: String): Flow<List<Quote>> {
        return repository.getQuotesByCustomer(customerName)
    }

    fun getQuotesByFurnitureType(furnitureType: String): Flow<List<Quote>> {
        return repository.getQuotesByFurnitureType(furnitureType)
    }

    fun saveQuote(quote: Quote) {
        viewModelScope.launch {
            repository.insertQuote(quote)
        }
    }

    fun updateQuote(quote: Quote) {
        viewModelScope.launch {
            repository.updateQuote(quote)
        }
    }

    fun deleteQuote(quote: Quote) {
        viewModelScope.launch {
            repository.deleteQuote(quote)
        }
    }
}
