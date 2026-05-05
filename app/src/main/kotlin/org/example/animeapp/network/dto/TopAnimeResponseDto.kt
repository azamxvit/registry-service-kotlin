package org.example.animeapp.network.dto

import com.google.gson.annotations.SerializedName

data class TopAnimeResponseDto(
    @SerializedName("data")
    val data: List<AnimeDto>,
)

data class AnimeDto(
    @SerializedName("mal_id")
    val id: Long,
    @SerializedName("title")
    val title: String,
    @SerializedName("images")
    val images: ImagesDto,
    @SerializedName("score")
    val score: Double?,
    @SerializedName("episodes")
    val episodes: Int?,
)
