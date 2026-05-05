package org.example.animeapp.network.api

import org.example.animeapp.network.dto.TopAnimeResponseDto
import org.example.animeapp.network.dto.TopCharactersResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface JikanApiService {
    @GET("v4/top/anime")
    suspend fun getTopAnime(@Query("limit") limit: Int = 15): TopAnimeResponseDto

    @GET("v4/anime")
    suspend fun searchAnime(
        @Query("q") query: String,
        @Query("limit") limit: Int = 24,
    ): TopAnimeResponseDto

    @GET("v4/top/characters")
    suspend fun getTopCharacters(@Query("limit") limit: Int = 15): TopCharactersResponseDto
}
