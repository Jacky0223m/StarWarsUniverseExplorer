package com.example.starwarsuniverseexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsuniverseexplorer.data.model.Person
import com.example.starwarsuniverseexplorer.data.repository.StarWarsRepository
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PeopleViewModel : ViewModel() {

    private val repo = StarWarsRepository()

    private val _state =
        MutableStateFlow<NetworkResult<List<Person>>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<List<Person>>> = _state

    fun loadPeople() {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            _state.value = repo.getPeople()
        }
    }
}
