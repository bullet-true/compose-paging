package com.zerocool.rickmortyapp.data.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val image: String,
    val location: LocationInfo,
    val origin: OriginInfo,
    val episode: List<String>
)