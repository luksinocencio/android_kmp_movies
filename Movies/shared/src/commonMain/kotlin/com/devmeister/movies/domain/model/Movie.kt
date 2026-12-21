package com.devmeister.movies.domain.model

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterUrl: String,
    val genres: List<Genre>? = null,
    val year: Int,
    val duration: String?,
    val rating: String,
    val castMembers: List<CastMember>?,
    val movieTrailerYoutubeKey: String?
)

// fake object
val movie1 = Movie(
    id = 1,
    title = "A Minecraft Movie",
    overview = "Movie Overview",
    posterUrl = "https://example.com.br",
    genres = listOf(genre1, genre2),
    year = 2022,
    duration = "2h 36min",
    rating = "8.5",
    castMembers = listOf(
        castMember1,
        castMember2
    ),
    movieTrailerYoutubeKey = "link_do_video"
)