package org.example.animeapp.model

import org.example.animeapp.network.dto.AnimeDto

data class AnimeUiModel(
    val id: Long,
    val title: String,
    val imageUrl: String,
    val score: Double,
    val episodes: Int,
)

fun AnimeDto.toUiModel(): AnimeUiModel =
    AnimeUiModel(
        id = id,
        title = title,
        imageUrl = images.jpg.imageUrl,
        score = score ?: 0.0,
        episodes = episodes ?: 0,
    )
