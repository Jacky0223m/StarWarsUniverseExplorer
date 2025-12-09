    package com.example.starwarsuniverseexplorer.data.model

    import com.google.gson.annotations.SerializedName

    data class PeopleResponse(
        val count: Int,
        val next: String?,
        val previous: String?,
        val results: List<Person>
    )

    data class Person(
        val name: String,
        val height: String,
        val mass: String,
        @SerializedName("hair_color") val hairColor: String,
        @SerializedName("skin_color") val skinColor: String,
        @SerializedName("eye_color") val eyeColor: String,
        @SerializedName("birth_year") val birthYear: String,
        val gender: String,
        val homeworld: String,
        val films: List<String>,
        val url: String
    )

