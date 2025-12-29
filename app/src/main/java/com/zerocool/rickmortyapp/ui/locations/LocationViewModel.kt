package com.zerocool.rickmortyapp.ui.locations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.zerocool.rickmortyapp.data.models.Location
import com.zerocool.rickmortyapp.data.network.RetrofitClient
import com.zerocool.rickmortyapp.data.paging.LocationPagingSource
import com.zerocool.rickmortyapp.data.repository.LocationRepository
import kotlinx.coroutines.flow.Flow

class LocationViewModel : ViewModel() {
    private val repository = LocationRepository(RetrofitClient.api)
    val locations: Flow<PagingData<Location>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { LocationPagingSource(RetrofitClient.api) }
    ).flow.cachedIn(viewModelScope)
}