package com.devmeister.movies.ui.movies

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.devmeister.movies.domain.model.movie1
import com.devmeister.movies.ui.components.MoviesSection

@Composable
fun MovieListRoutes() {
    MovieListScreen()
}

@Composable
fun MovieListScreen() {
    Scaffold() { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            item {
                MoviesSection(
                    title = "Popular Movie",
                    movies = List(10) { movie1 }
                )
            }

            item {
                MoviesSection(
                    title = "Top Rated Movies",
                    movies = List(10) { movie1 }
                )
            }

            item {
                MoviesSection(
                    title = "Upcoming Movies",
                    movies = List(10) { movie1 }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MovieListScreenPreview() {
    MovieListScreen()
}