package org.example.animeapp.model

data class AnimeUi(
    val title: String,
    val imageUrl: String,
    val genresText: String,
    val episodesText: String,
    val yearText: String
)

data class CharacterUi(
    val name: String,
    val imageUrl: String
)