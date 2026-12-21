package com.devmeister.movies.domain.model

data class Genre(
    val id: Int,
    val name: String
)

val genre1 = Genre(
    1,
    "Action"
)

val genre2 = Genre(
    2,
    "Adventure"
)