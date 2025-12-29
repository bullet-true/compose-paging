package com.zerocool.rickmortyapp.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.zerocool.rickmortyapp.data.models.Location
import com.zerocool.rickmortyapp.data.network.RickAndMortyApi

class LocationPagingSource(
    private val api: RickAndMortyApi
) : PagingSource<Int, Location>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Location> {
        return try {
            val page = params.key ?: 1
            val response = api.getLocations(page)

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

    override fun getRefreshKey(state: PagingState<Int, Location>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}