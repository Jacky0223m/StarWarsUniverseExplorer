package com.example.starwarsuniverseexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsuniverseexplorer.data.model.Starship
import com.example.starwarsuniverseexplorer.data.repository.StarWarsRepository
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StarshipsViewModel : ViewModel() {

    private val repo = StarWarsRepository()

    private val _state =
        MutableStateFlow<NetworkResult<List<Starship>>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<List<Starship>>> = _state

    fun loadStarships() {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            _state.value = repo.getStarships()
        }
    }
}
