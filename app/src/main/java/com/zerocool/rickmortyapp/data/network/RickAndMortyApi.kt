package com.zerocool.rickmortyapp.data.network

import com.zerocool.rickmortyapp.data.models.Character
import com.zerocool.rickmortyapp.data.models.CharacterResponse
import com.zerocool.rickmortyapp.data.models.LocationResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): CharacterResponse

    @GET("location")
    suspend fun getLocations(@Query("page") page: Int): LocationResponse

    @GET("character/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Character
}