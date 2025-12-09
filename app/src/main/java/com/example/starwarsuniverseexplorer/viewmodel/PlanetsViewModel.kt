package com.example.starwarsuniverseexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsuniverseexplorer.data.model.Planet
import com.example.starwarsuniverseexplorer.data.repository.StarWarsRepository
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlanetsViewModel : ViewModel() {

    private val repo = StarWarsRepository()

    private val _state =
        MutableStateFlow<NetworkResult<List<Planet>>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<List<Planet>>> = _state

    fun loadPlanets() {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            _state.value = repo.getPlanets()
        }
    }
}
