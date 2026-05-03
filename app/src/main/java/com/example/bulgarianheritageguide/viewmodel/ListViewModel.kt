package com.example.bulgarianheritageguide.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.bulgarianheritageguide.model.Category
import com.example.bulgarianheritageguide.model.HeritageObject
import com.example.bulgarianheritageguide.repository.HeritageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ListUiState(
    val items: List<HeritageObject> = emptyList(),
    val favoriteIds: Set<Int> = emptySet(),
    val ratings: Map<Int, Float> = emptyMap(),
    val selectedCategory: Category? = null,
    val query: String = ""
)

class ListViewModel(
    private val repository: HeritageRepository,
    localeRevision: StateFlow<Int>
) : ViewModel() {
    private val query = MutableStateFlow("")
    private val selectedCategory = MutableStateFlow<Category?>(null)
    val uiState: StateFlow<ListUiState> = combine(
        repository.favoritesFlow,
        repository.ratingsFlow,
        query,
        selectedCategory,
        localeRevision
    ) { favoriteIds, ratings, queryText, category, _ ->
        val allItems = repository.getAllHeritageObjects()
        val filtered = allItems.filter { item ->
            val matchesQuery = queryText.isBlank() ||
                item.name.contains(queryText, ignoreCase = true) ||
                item.shortDescription.contains(queryText, ignoreCase = true)
            val matchesCategory = category == null || item.category == category
            matchesQuery && matchesCategory
        }
        ListUiState(
            items = filtered,
            favoriteIds = favoriteIds,
            ratings = ratings,
            selectedCategory = category,
            query = queryText
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ListUiState())

    fun onSearchQueryChanged(value: String) {
        query.value = value
    }

    fun onCategorySelected(category: Category?) {
        selectedCategory.value = category
    }

    fun toggleFavorite(heritageId: Int, currentFavorite: Boolean) {
        viewModelScope.launch {
            repository.setFavorite(heritageId, !currentFavorite)
        }
    }
}

class ListViewModelFactory(
    private val repository: HeritageRepository,
    private val localeRevision: StateFlow<Int>
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ListViewModel(repository, localeRevision) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
