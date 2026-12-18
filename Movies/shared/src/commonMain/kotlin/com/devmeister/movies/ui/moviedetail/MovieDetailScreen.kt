package com.devmeister.movies.ui.moviedetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.devmeister.movies.domain.model.Movie
import com.devmeister.movies.domain.model.movie1

@Composable
fun MovieDetailRoute(modifier: Modifier = Modifier) {
    MovieDetailScreen(movie = movie1)
}

@Composable
fun MovieDetailScreen(movie: Movie) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
        ) {
            
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MovieDetailScreenPreview() {
    MovieDetailScreen(movie = movie1)
}