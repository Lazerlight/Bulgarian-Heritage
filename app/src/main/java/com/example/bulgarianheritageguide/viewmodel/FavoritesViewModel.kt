package com.example.bulgarianheritageguide.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.bulgarianheritageguide.model.HeritageObject
import com.example.bulgarianheritageguide.repository.HeritageRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FavoritesUiState(
    val items: List<HeritageObject> = emptyList(),
    val favoriteIds: Set<Int> = emptySet(),
    val ratings: Map<Int, Float> = emptyMap()
)

class FavoritesViewModel(
    private val repository: HeritageRepository,
    localeRevision: StateFlow<Int>
) : ViewModel() {
    val uiState: StateFlow<FavoritesUiState> = combine(
        repository.favoritesFlow,
        repository.ratingsFlow,
        localeRevision
    ) { favoriteIds, ratings, _ ->
            val allItems = repository.getAllHeritageObjects()
            FavoritesUiState(
                items = allItems.filter { it.id in favoriteIds },
                favoriteIds = favoriteIds,
                ratings = ratings
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FavoritesUiState())

    fun removeFromFavorites(heritageId: Int) {
        viewModelScope.launch {
            repository.setFavorite(heritageId, false)
        }
    }
}

class FavoritesViewModelFactory(
    private val repository: HeritageRepository,
    private val localeRevision: StateFlow<Int>
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FavoritesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FavoritesViewModel(repository, localeRevision) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
