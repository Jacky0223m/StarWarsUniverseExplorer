package com.example.starwarsuniverseexplorer.data.remote

import com.example.starwarsuniverseexplorer.data.model.PeopleResponse
import com.example.starwarsuniverseexplorer.data.model.Person
import com.example.starwarsuniverseexplorer.data.model.FilmsResponse
import com.example.starwarsuniverseexplorer.data.model.Film
import com.example.starwarsuniverseexplorer.data.model.PlanetsResponse
import com.example.starwarsuniverseexplorer.data.model.Planet
import com.example.starwarsuniverseexplorer.data.model.StarshipResponse
import com.example.starwarsuniverseexplorer.data.model.Starship
import com.example.starwarsuniverseexplorer.data.model.VehicleResponse
import com.example.starwarsuniverseexplorer.data.model.Vehicle
import retrofit2.http.GET
import retrofit2.http.Path

interface StarWarsApiService {

    @GET("people/")
    suspend fun getPeople(): PeopleResponse

    @GET("people/{id}/")
    suspend fun getPersonDetail(@Path("id") id: Int): Person

    @GET("films/")
    suspend fun getFilms(): FilmsResponse

    @GET("films/{id}/")
    suspend fun getFilmDetail(@Path("id") id: Int): Film

    @GET("planets/")
    suspend fun getPlanets(): PlanetsResponse

    @GET("starships/")
    suspend fun getStarships(): StarshipResponse

    @GET("vehicles/")
    suspend fun getVehicles(): VehicleResponse
}
