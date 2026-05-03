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

data class DetailUiState(
    val item: HeritageObject? = null,
    val isFavorite: Boolean = false,
    val rating: Float = 0f
)

class DetailViewModel(
    private val repository: HeritageRepository,
    heritageId: Int
) : ViewModel() {
    private val item = repository.getHeritageById(heritageId)

    val uiState: StateFlow<DetailUiState> = combine(
        repository.favoritesFlow,
        repository.ratingsFlow
    ) { favoriteIds, ratings ->
            DetailUiState(
                item = item,
                isFavorite = item?.id in favoriteIds,
                rating = ratings[item?.id] ?: 0f
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailUiState(item = item))

    fun toggleFavorite() {
        val current = uiState.value
        val id = current.item?.id ?: return
        viewModelScope.launch {
            repository.setFavorite(id, !current.isFavorite)
        }
    }

    suspend fun markAsVisited() {
        val id = item?.id ?: return
        repository.setFavorite(id, true)
    }

    fun getNextHeritageIdAfterCurrent(): Int? {
        val id = item?.id ?: return null
        return repository.getNextHeritageIdAfter(id)
    }

    fun setRating(value: Float) {
        val id = item?.id ?: return
        viewModelScope.launch {
            repository.setRating(id, value)
        }
    }
}

class DetailViewModelFactory(
    private val repository: HeritageRepository,
    private val heritageId: Int
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DetailViewModel(repository, heritageId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
