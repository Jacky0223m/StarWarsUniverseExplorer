package com.example.starwarsuniverseexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsuniverseexplorer.data.model.Film
import com.example.starwarsuniverseexplorer.data.repository.StarWarsRepository
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FilmsViewModel : ViewModel() {

    private val repo = StarWarsRepository()

    private val _state =
        MutableStateFlow<NetworkResult<List<Film>>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<List<Film>>> = _state

    fun loadFilms() {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            _state.value = repo.getFilms()
        }
    }
}
