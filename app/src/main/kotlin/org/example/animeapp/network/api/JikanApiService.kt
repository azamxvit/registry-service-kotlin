package org.example.animeapp.network.api

import org.example.animeapp.network.dto.TopAnimeResponse
import org.example.animeapp.network.dto.TopCharactersResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface JikanApiService {
    @GET("top/anime")
    suspend fun getTopAnime(@Query("limit") limit: Int = 15): TopAnimeResponse

    @GET("top/characters")
    suspend fun getTopCharacters(@Query("limit") limit: Int = 15): TopCharactersResponse
}

object ApiClient {
    private const val BASE_URL = "https://api.jikan.moe/v4/"
    val api: JikanApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(JikanApiService::class.java)
    }
}