package org.example.animeapp.model

data class CharacterUiModel(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val favorites: Int? = null,
)
