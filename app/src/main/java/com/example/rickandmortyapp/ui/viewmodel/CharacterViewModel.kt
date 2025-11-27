package com.example.rickandmortyapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmortyapp.data.remote.model.Character
import com.example.rickandmortyapp.data.remote.model.CharacterResponse
import com.example.rickandmortyapp.data.repository.CharacterRepository
import com.example.rickandmortyapp.data.repository.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {
    private val repository = CharacterRepository()

    private val _characters = MutableStateFlow<NetworkResult<CharacterResponse>>(NetworkResult.Loading())
    val characters: StateFlow<NetworkResult<CharacterResponse>> = _characters.asStateFlow()

    private val _selectedCharacter = MutableStateFlow<NetworkResult<Character>>(NetworkResult.Loading())
    val selectedCharacter: StateFlow<NetworkResult<Character>> = _selectedCharacter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters(page: Int = 1) {
        viewModelScope.launch {
            repository.getCharacters(page).collect { result ->
                _characters.value = result
            }
        }
    }

    fun loadCharacterById(id: Int) {
        viewModelScope.launch {
            repository.getCharacterById(id).collect { result ->
                _selectedCharacter.value = result
            }
        }
    }

    fun searchCharacters(name: String) {
        _searchQuery.value = name

        if (name.isBlank()) {
            loadCharacters()
            return
        }

        viewModelScope.launch {
            repository.searchCharacters(name).collect { result ->
                _characters.value = result
            }
        }
    }

    fun refresh() {
        loadCharacters()
    }
}