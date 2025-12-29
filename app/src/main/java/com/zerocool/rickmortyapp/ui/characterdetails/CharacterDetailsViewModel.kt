package com.zerocool.rickmortyapp.ui.characterdetails

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zerocool.rickmortyapp.data.models.Character
import com.zerocool.rickmortyapp.data.network.RetrofitClient
import com.zerocool.rickmortyapp.data.repository.CharacterRepository
import kotlinx.coroutines.launch

class CharacterDetailsViewModel : ViewModel() {
    private val repository = CharacterRepository(RetrofitClient.api)

    private val _state = mutableStateOf(CharacterDetailsState())
    val state: State<CharacterDetailsState> = _state

    data class CharacterDetailsState(
        val character: Character? = null,
        val isLoading: Boolean = false,
        val error: String? = null
    )

    fun loadCharacter(characterId: Int) {
        _state.value = CharacterDetailsState(isLoading = true)

        viewModelScope.launch {
            val result = repository.getCharacterById(characterId)
            _state.value = when {
                result.isSuccess -> CharacterDetailsState(character = result.getOrNull())
                else -> CharacterDetailsState(
                    error = result.exceptionOrNull()?.message
                        ?: "Не удалось загрузить данные персонажа"
                )
            }
        }
    }

    fun retry(characterId: Int) {
        loadCharacter(characterId)
    }
}