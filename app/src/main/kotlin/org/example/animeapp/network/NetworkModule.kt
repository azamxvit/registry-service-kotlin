package org.example.animeapp.network

import org.example.animeapp.network.api.JikanApiService
import org.example.animeapp.repository.AnimeRepository
import org.example.animeapp.repository.AnimeRepositoryImpl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {
    private const val BASE_URL = "https://api.jikan.moe/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val jikanApi: JikanApiService by lazy {
        retrofit.create(JikanApiService::class.java)
    }

    val animeRepository: AnimeRepository by lazy {
        AnimeRepositoryImpl(jikanApi)
    }
}
