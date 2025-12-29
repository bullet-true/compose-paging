package com.zerocool.rickmortyapp.data.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class OriginInfo(
    val name: String,
    val url: String
)