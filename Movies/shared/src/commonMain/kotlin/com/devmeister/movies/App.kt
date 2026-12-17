package com.devmeister.movies

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.devmeister.movies.navigation.AppRoutes
import com.devmeister.movies.ui.movies.MovieListRoutes

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()

        NavHost(navController = navController, startDestination = AppRoutes.MovieList) {
            composable<AppRoutes.MovieList> {
                MovieListRoutes()
            }

            composable<AppRoutes.MovieDetails> {

            }
        }
    }
}
