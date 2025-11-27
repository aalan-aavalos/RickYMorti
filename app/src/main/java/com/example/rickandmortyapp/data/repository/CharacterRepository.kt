package com.example.rickandmortyapp.data.repository

import com.example.rickandmortyapp.data.remote.ApiClient
import com.example.rickandmortyapp.data.remote.model.Character
import com.example.rickandmortyapp.data.remote.model.CharacterResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class CharacterRepository {
    private val apiService = ApiClient.apiService

    fun getCharacters(page: Int = 1): Flow<NetworkResult<CharacterResponse>> = flow {
        emit(NetworkResult.Loading())

        try {
            val response = apiService.getCharacters(page)

            if (response.isSuccessful && response.body() != null) {
                emit(NetworkResult.Success(response.body()!!))
            } else {
                emit(NetworkResult.Error("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(NetworkResult.Error(e.message ?: "Error desconocido"))
        }
    }.flowOn(Dispatchers.IO)

    fun getCharacterById(id: Int): Flow<NetworkResult<Character>> = flow {
        emit(NetworkResult.Loading())

        try {
            val response = apiService.getCharacterById(id)

            if (response.isSuccessful && response.body() != null) {
                emit(NetworkResult.Success(response.body()!!))
            } else {
                emit(NetworkResult.Error("Personaje no encontrado"))
            }
        } catch (e: Exception) {
            emit(NetworkResult.Error(e.message ?: "Error al cargar personaje"))
        }
    }.flowOn(Dispatchers.IO)

    fun searchCharacters(name: String): Flow<NetworkResult<CharacterResponse>> = flow {
        emit(NetworkResult.Loading())

        try {
            val response = apiService.searchCharacters(name)

            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                if (body.results.isEmpty()) {
                    emit(NetworkResult.Error("No se encontraron personajes"))
                } else {
                    emit(NetworkResult.Success(body))
                }
            } else {
                emit(NetworkResult.Error("Error en la búsqueda"))
            }
        } catch (e: Exception) {
            emit(NetworkResult.Error(e.message ?: "Error de red"))
        }
    }.flowOn(Dispatchers.IO)
}