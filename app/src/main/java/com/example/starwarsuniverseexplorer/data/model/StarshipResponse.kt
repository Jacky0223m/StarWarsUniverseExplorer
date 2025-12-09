package com.example.starwarsuniverseexplorer.data.model

data class StarshipResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Starship>
)

data class Starship(
    val name: String,
    val model: String,
    val manufacturer: String,
    val url: String
)
