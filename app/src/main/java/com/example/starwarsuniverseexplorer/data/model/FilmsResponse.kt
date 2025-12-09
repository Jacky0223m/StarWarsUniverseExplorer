package com.example.starwarsuniverseexplorer.data.model

data class FilmsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Film>
)

data class Film(
    val title: String,
    val episode_id: Int,
    val opening_crawl: String,
    val director: String,
    val producer: String,
    val release_date: String,
    val url: String
)
