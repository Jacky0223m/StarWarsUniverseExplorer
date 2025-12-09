package com.example.starwarsuniverseexplorer.data.repository

import com.example.starwarsuniverseexplorer.data.model.Person
import com.example.starwarsuniverseexplorer.data.model.PeopleResponse
import com.example.starwarsuniverseexplorer.data.model.Film
import com.example.starwarsuniverseexplorer.data.model.FilmsResponse
import com.example.starwarsuniverseexplorer.data.model.Planet
import com.example.starwarsuniverseexplorer.data.model.PlanetsResponse
import com.example.starwarsuniverseexplorer.data.model.Starship
import com.example.starwarsuniverseexplorer.data.model.StarshipResponse
import com.example.starwarsuniverseexplorer.data.model.Vehicle
import com.example.starwarsuniverseexplorer.data.model.VehicleResponse

import com.example.starwarsuniverseexplorer.data.remote.RetrofitClient
import com.example.starwarsuniverseexplorer.utils.NetworkResult

class StarWarsRepository {
    private val api = RetrofitClient.api

    // --- PEOPLE ---
    suspend fun getPeople(): NetworkResult<List<Person>> {   // ← CAMBIAR AQUÍ
        return try {
            val result = api.getPeople().results
            NetworkResult.Success(result)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Error desconocido")
        }
    }

    suspend fun getPersonDetail(id: Int): NetworkResult<Person> {  // ← CAMBIAR AQUÍ
        return try {
            val result = api.getPersonDetail(id)
            NetworkResult.Success(result)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Error desconocido")
        }
    }

    // --- FILMS ---
    suspend fun getFilms(): NetworkResult<List<Film>> {   // ← CAMBIAR AQUÍ
        return try {
            val result = api.getFilms().results
            NetworkResult.Success(result)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Error desconocido")
        }
    }

    suspend fun getFilmDetail(id: Int): NetworkResult<Film> {   // ← CAMBIAR AQUÍ
        return try {
            val result = api.getFilmDetail(id)
            NetworkResult.Success(result)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Error desconocido")
        }
    }

    // --- PLANETS ---
    suspend fun getPlanets(): NetworkResult<List<Planet>> {
        return try {
            val result = api.getPlanets().results
            NetworkResult.Success(result)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Error desconocido")
        }
    }

    // --- STARSHIPS ---
    suspend fun getStarships(): NetworkResult<List<Starship>> {   // ← CAMBIAR AQUÍ
        return try {
            val result = api.getStarships().results
            NetworkResult.Success(result)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Error desconocido")
        }
    }

    // --- VEHICLES ---
    suspend fun getVehicles(): NetworkResult<List<Vehicle>> {
        return try {
            val result = api.getVehicles().results
            NetworkResult.Success(result)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Error desconocido")
        }
    }
}