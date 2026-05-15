package com.kashtakala.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kashtakala.model.Design
import com.kashtakala.repository.DesignRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/**
 * ViewModel for Design Catalog
 */
class DesignViewModel(private val repository: DesignRepository) : ViewModel() {

    val allDesigns: Flow<List<Design>> = repository.getAllDesigns()
    val favoriteDesigns: Flow<List<Design>> = repository.getFavoriteDesigns()

    fun getDesignsByCategory(category: String): Flow<List<Design>> {
        return repository.getDesignsByCategory(category)
    }

    fun toggleFavorite(design: Design) {
        viewModelScope.launch {
            repository.updateFavoriteStatus(design.id, !design.isFavorite)
        }
    }

    fun deleteDesign(design: Design) {
        viewModelScope.launch {
            repository.deleteDesign(design)
        }
    }

    fun insertDesign(design: Design) {
        viewModelScope.launch {
            repository.insertDesign(design)
        }
    }
}
