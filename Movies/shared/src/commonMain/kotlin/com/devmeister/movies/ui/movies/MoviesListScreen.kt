package com.devmeister.movies.ui.movies

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.devmeister.movies.data.network.IMAGE_SMALL_BASE_URL
import com.devmeister.movies.data.network.KtorClient
import com.devmeister.movies.domain.model.Movie
import com.devmeister.movies.domain.model.movie1
import com.devmeister.movies.ui.components.MoviesSection

@Composable
fun MovieListRoutes() {

    var popularMovies by remember {
        mutableStateOf(emptyList<Movie>())
    }

    LaunchedEffect(Unit) {
        val response = KtorClient.getMovies("popular")
        popularMovies = response.results.map { movieResponse ->
            Movie(
                id = movieResponse.id,
                title = movieResponse.title,
                overview = movieResponse.overview,
                posterUrl = "$IMAGE_SMALL_BASE_URL${movieResponse.posterPath}"
            )
        }
    }

    MoviesListScreen(
        popularMovies = popularMovies
    )
}

@Composable
fun MoviesListScreen(
    popularMovies: List<Movie>
) {
    Scaffold() { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            item {
                MoviesSection(
                    title = "Popular Movie",
                    movies = popularMovies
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
fun MoviesListScreenPreview() {
    MoviesListScreen(popularMovies = listOf(movie1))
}