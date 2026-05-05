package org.example.animeapp.network.dto

import com.google.gson.annotations.SerializedName
import org.example.animeapp.model.CharacterUiModel

data class TopCharactersResponseDto(
    @SerializedName("data")
    val data: List<CharacterDto>,
)

data class CharacterDto(
    @SerializedName("mal_id")
    val malId: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("images")
    val images: ImagesDto,
    @SerializedName("favorites")
    val favorites: Int? = null,
)

fun CharacterDto.toUiModel(): CharacterUiModel =
    CharacterUiModel(
        id = malId,
        name = name,
        imageUrl = images.jpg.imageUrl,
        favorites = favorites,
    )
