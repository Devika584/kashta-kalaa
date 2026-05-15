package com.kashtakala.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kashtakala.model.PortfolioItem
import com.kashtakala.repository.PortfolioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/**
 * ViewModel for Portfolio Management
 */
class PortfolioViewModel(private val repository: PortfolioRepository) : ViewModel() {

    val allPortfolioItems: Flow<List<PortfolioItem>> = repository.getAllPortfolioItems()
    val portfolioItemsSortedByDate: Flow<List<PortfolioItem>> =
        repository.getPortfolioItemsSortedByDate()

    fun addPortfolioItem(item: PortfolioItem) {
        viewModelScope.launch {
            repository.insertPortfolioItem(item)
        }
    }

    fun updatePortfolioItem(item: PortfolioItem) {
        viewModelScope.launch {
            repository.updatePortfolioItem(item)
        }
    }

    fun deletePortfolioItem(item: PortfolioItem) {
        viewModelScope.launch {
            repository.deletePortfolioItem(item)
        }
    }
}
