package com.zerocool.rickmortyapp.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.zerocool.rickmortyapp.data.models.Character
import com.zerocool.rickmortyapp.data.network.RickAndMortyApi

class CharacterPagingSource(
    private val api: RickAndMortyApi
) : PagingSource<Int, Character>() {
    override fun getRefreshKey(state: PagingState<Int, Character>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> {
        return try {
            val page = params.key ?: 1
            val response = api.getCharacters(page)

            val nextPage = if (response.info.next != null) page + 1 else null
            val prevPage = if (response.info.prev != null) page - 1 else null

            LoadResult.Page(
                data = response.results,
                prevKey = prevPage,
                nextKey = nextPage
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}