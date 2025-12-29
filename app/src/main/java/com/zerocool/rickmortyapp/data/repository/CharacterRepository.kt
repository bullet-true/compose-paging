package com.zerocool.rickmortyapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.zerocool.rickmortyapp.data.models.Character
import com.zerocool.rickmortyapp.data.network.RickAndMortyApi
import com.zerocool.rickmortyapp.data.paging.CharacterPagingSource
import kotlinx.coroutines.flow.Flow

class CharacterRepository(private val api: RickAndMortyApi) {
    fun getCharacters(): Flow<PagingData<Character>> {
        return Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = { CharacterPagingSource(api) }
        ).flow
    }

    suspend fun getCharacterById(id: Int): Result<Character> {
        return try {
            val character = api.getCharacterById(id)
            Result.success(character)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}