package com.example.starwarsuniverseexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsuniverseexplorer.data.model.Film
import com.example.starwarsuniverseexplorer.data.repository.StarWarsRepository
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FilmDetailViewModel : ViewModel() {

    private val repo = StarWarsRepository()

    // StateFlow tipado: NetworkResult<Film>
    private val _state = MutableStateFlow<NetworkResult<Film>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<Film>> = _state

    fun loadFilm(id: Int) {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            _state.value = repo.getFilmDetail(id)
        }
    }
}
