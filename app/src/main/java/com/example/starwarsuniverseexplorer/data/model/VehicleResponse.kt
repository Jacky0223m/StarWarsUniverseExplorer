package com.example.starwarsuniverseexplorer.data.model

data class VehicleResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Vehicle>
)

data class Vehicle(
    val name: String,
    val model: String,
    val manufacturer: String,
    val url: String
)
