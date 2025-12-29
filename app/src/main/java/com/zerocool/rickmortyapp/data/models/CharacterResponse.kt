package com.zerocool.rickmortyapp.data.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CharacterResponse(
    val info: Info,
    val results: List<Character>
)