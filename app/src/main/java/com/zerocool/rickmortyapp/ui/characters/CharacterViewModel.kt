package com.zerocool.rickmortyapp.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.zerocool.rickmortyapp.data.models.Character
import com.zerocool.rickmortyapp.data.network.RetrofitClient
import com.zerocool.rickmortyapp.data.paging.CharacterPagingSource
import com.zerocool.rickmortyapp.data.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class CharacterViewModel : ViewModel() {
    private val repository = CharacterRepository(RetrofitClient.api)
    val characters: Flow<PagingData<Character>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { CharacterPagingSource(RetrofitClient.api) }
    ).flow.cachedIn(viewModelScope)
}