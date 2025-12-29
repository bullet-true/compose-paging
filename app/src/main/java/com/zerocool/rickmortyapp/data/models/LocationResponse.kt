package com.zerocool.rickmortyapp.data.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class LocationResponse(
    val info: Info,
    val results: List<Location>
)