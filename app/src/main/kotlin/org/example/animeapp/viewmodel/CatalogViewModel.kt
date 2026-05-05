package org.example.animeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.animeapp.model.AnimeUiModel
import org.example.animeapp.repository.AnimeRepository

sealed interface CatalogUiState {
    data object Idle : CatalogUiState
    data object Loading : CatalogUiState
    data class Success(val data: List<AnimeUiModel>) : CatalogUiState
    data class Error(val message: String) : CatalogUiState
    data object EmptyList : CatalogUiState
}

class CatalogViewModel(
    private val repository: AnimeRepository,
) : ViewModel() {

    private val vmJob = SupervisorJob()
    private val vmScope = CoroutineScope(vmJob + Dispatchers.Main.immediate)

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _uiState = MutableStateFlow<CatalogUiState>(CatalogUiState.Idle)
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    fun updateQuery(query: String) {
        _searchQuery.value = query
    }

    fun performSearch() {
        val q = _searchQuery.value.trim()
        if (q.isEmpty()) {
            _uiState.value = CatalogUiState.Idle
            return
        }
        vmScope.launch {
            _uiState.value = CatalogUiState.Loading
            _uiState.value = repository.searchAnime(q).fold(
                onSuccess = { list ->
                    if (list.isEmpty()) CatalogUiState.EmptyList else CatalogUiState.Success(list)
                },
                onFailure = { e ->
                    CatalogUiState.Error(e.message ?: "Ошибка поиска")
                },
            )
        }
    }

    fun retrySearch() {
        performSearch()
    }

    override fun onCleared() {
        vmJob.cancel()
        super.onCleared()
    }

    companion object {
        fun factory(repository: AnimeRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    require(modelClass.isAssignableFrom(CatalogViewModel::class.java)) {
                        "Unknown ViewModel class: ${modelClass.name}"
                    }
                    return CatalogViewModel(repository) as T
                }
            }
    }
}
