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

sealed interface TopAnimeUiState {
    data object Loading : TopAnimeUiState
    data class Success(val data: List<AnimeUiModel>) : TopAnimeUiState
    data class Error(val message: String) : TopAnimeUiState
}

class TopAnimeViewModel(
    private val repository: AnimeRepository,
) : ViewModel() {

    private val vmJob = SupervisorJob()
    private val vmScope = CoroutineScope(vmJob + Dispatchers.Main.immediate)

    private val _uiState = MutableStateFlow<TopAnimeUiState>(TopAnimeUiState.Loading)
    val uiState: StateFlow<TopAnimeUiState> = _uiState.asStateFlow()

    init {
        loadTopAnime()
    }

    fun retryTopAnime() {
        loadTopAnime()
    }

    private fun loadTopAnime() {
        vmScope.launch {
            _uiState.value = TopAnimeUiState.Loading
            _uiState.value = repository.getTopAnime().fold(
                onSuccess = { TopAnimeUiState.Success(it) },
                onFailure = { e ->
                    TopAnimeUiState.Error(e.message ?: "Error loading top anime")
                },
            )
        }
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
                    require(modelClass.isAssignableFrom(TopAnimeViewModel::class.java)) {
                        "Unknown ViewModel class: ${modelClass.name}"
                    }
                    return TopAnimeViewModel(repository) as T
                }
            }
    }
}
