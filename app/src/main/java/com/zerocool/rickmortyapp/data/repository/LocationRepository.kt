package com.zerocool.rickmortyapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.zerocool.rickmortyapp.data.models.Location
import com.zerocool.rickmortyapp.data.network.RickAndMortyApi
import com.zerocool.rickmortyapp.data.paging.LocationPagingSource
import kotlinx.coroutines.flow.Flow

class LocationRepository(private val api: RickAndMortyApi) {
    fun getLocations(): Flow<PagingData<Location>> {
        return Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = { LocationPagingSource(api) }
        ).flow
    }
}