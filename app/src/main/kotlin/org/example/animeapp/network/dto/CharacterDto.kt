package org.example.animeapp.network.dto

data class TopCharactersResponse(val data: List<CharacterEntryDto>)
data class CharacterEntryDto(val character: CharacterDto)
data class CharacterDto(val name: String, val images: ImagesDto)