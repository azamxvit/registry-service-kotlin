package org.example.animeapp.network.dto

import com.google.gson.annotations.SerializedName

data class ImagesDto(
    @SerializedName("jpg")
    val jpg: JpgDto,
)

data class JpgDto(
    @SerializedName("image_url")
    val imageUrl: String,
)
