package com.example.starwarsuniverseexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsuniverseexplorer.data.model.Person
import com.example.starwarsuniverseexplorer.data.repository.StarWarsRepository
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PersonDetailViewModel : ViewModel() {

    private val repo = StarWarsRepository()

    private val _state =
        MutableStateFlow<NetworkResult<Person>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<Person>> = _state

    fun loadPerson(id: Int) {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            _state.value = repo.getPersonDetail(id)
        }
    }
}
