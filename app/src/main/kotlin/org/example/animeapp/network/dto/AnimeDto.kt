package org.example.animeapp.network.dto

data class TopAnimeResponse(val data: List<AnimeDto>)

data class AnimeDto(
    val title: String,
    val episodes: Int?,
    val year: Int?,
    val genres: List<GenreDto> = emptyList(),
    val images: ImagesDto
)

data class GenreDto(val name: String)
data class ImagesDto(val jpg: JpgDto)
data class JpgDto(val image_url: String)