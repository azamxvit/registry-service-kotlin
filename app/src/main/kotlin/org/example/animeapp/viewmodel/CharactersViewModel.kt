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
import org.example.animeapp.model.CharacterUiModel
import org.example.animeapp.repository.AnimeRepository

sealed interface CharactersUiState {
    data object Loading : CharactersUiState
    data class Success(val data: List<CharacterUiModel>) : CharactersUiState
    data class Error(val message: String) : CharactersUiState
}

class CharactersViewModel(
    private val repository: AnimeRepository,
) : ViewModel() {

    private val vmJob = SupervisorJob()
    private val vmScope = CoroutineScope(vmJob + Dispatchers.Main.immediate)

    private val _uiState = MutableStateFlow<CharactersUiState>(CharactersUiState.Loading)
    val uiState: StateFlow<CharactersUiState> = _uiState.asStateFlow()

    init {
        loadTopCharacters()
    }

    fun retryTopCharacters() {
        loadTopCharacters()
    }

    private fun loadTopCharacters() {
        vmScope.launch {
            _uiState.value = CharactersUiState.Loading
            _uiState.value = repository.getTopCharacters().fold(
                onSuccess = { CharactersUiState.Success(it) },
                onFailure = { e ->
                    CharactersUiState.Error(e.message ?: "Ошибка загрузки персонажей")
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
                    require(modelClass.isAssignableFrom(CharactersViewModel::class.java)) {
                        "Unknown ViewModel class: ${modelClass.name}"
                    }
                    return CharactersViewModel(repository) as T
                }
            }
    }
}
