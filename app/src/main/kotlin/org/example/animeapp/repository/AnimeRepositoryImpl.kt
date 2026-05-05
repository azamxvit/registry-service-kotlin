package org.example.animeapp.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.example.animeapp.model.AnimeUiModel
import org.example.animeapp.model.CharacterUiModel
import org.example.animeapp.model.toUiModel
import org.example.animeapp.network.dto.toUiModel as characterToUiModel
import org.example.animeapp.network.api.JikanApiService

class AnimeRepositoryImpl(
    private val api: JikanApiService,
) : AnimeRepository {

    override suspend fun getTopAnime(): Result<List<AnimeUiModel>> =
        withContext(Dispatchers.IO) {
            runCatching {
                api.getTopAnime().data.map { it.toUiModel() }
            }
        }

    override suspend fun searchAnime(query: String): Result<List<AnimeUiModel>> =
        withContext(Dispatchers.IO) {
            runCatching {
                api.searchAnime(query = query).data.map { it.toUiModel() }
            }
        }

    override suspend fun getTopCharacters(): Result<List<CharacterUiModel>> =
        withContext(Dispatchers.IO) {
            runCatching {
                api.getTopCharacters().data.map { it.characterToUiModel() }
            }
        }
}
