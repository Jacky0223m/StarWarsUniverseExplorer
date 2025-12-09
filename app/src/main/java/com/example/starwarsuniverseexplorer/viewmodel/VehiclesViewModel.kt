package com.example.starwarsuniverseexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsuniverseexplorer.data.model.Vehicle
import com.example.starwarsuniverseexplorer.data.repository.StarWarsRepository
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class VehiclesViewModel : ViewModel() {

    private val repo = StarWarsRepository()

    private val _state =
        MutableStateFlow<NetworkResult<List<Vehicle>>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<List<Vehicle>>> = _state

    fun loadVehicles() {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            _state.value = repo.getVehicles()
        }
    }
}
