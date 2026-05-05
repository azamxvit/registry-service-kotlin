package org.example.animeapp.repository

import org.example.animeapp.model.AnimeUiModel
import org.example.animeapp.model.CharacterUiModel

interface AnimeRepository {
    suspend fun getTopAnime(): Result<List<AnimeUiModel>>
    suspend fun searchAnime(query: String): Result<List<AnimeUiModel>>
    suspend fun getTopCharacters(): Result<List<CharacterUiModel>>
}
