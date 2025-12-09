package com.example.starwarsuniverseexplorer.data.model

data class PlanetsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Planet>
)

data class Planet(
    val name: String,
    val climate: String,
    val population: String,
    val url: String
)
