package com.devmeister.movies.navigation

sealed interface AppRoutes {
    data object MovieList : AppRoutes
    data class MovieDetails(val id: Int) : AppRoutes
}