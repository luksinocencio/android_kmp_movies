package com.devmeister.movies

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.devmeister.movies.di.dataModule
import com.devmeister.movies.di.networkModule
import com.devmeister.movies.di.viewModelModule
import com.devmeister.movies.navigation.AppRoutes
import com.devmeister.movies.ui.moviedetail.MovieDetailRoute
import com.devmeister.movies.ui.moviedetail.MovieDetailScreen
import com.devmeister.movies.ui.movies.MovieListRoutes
import com.devmeister.movies.ui.theme.MoviesAppTheme
import org.koin.compose.KoinApplication

@Composable
@Preview
fun App() {
    KoinApplication(
        application = {
            modules(networkModule, dataModule, viewModelModule)
        }
    ) {
        MoviesAppTheme {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = AppRoutes.MovieList) {
                composable<AppRoutes.MovieList> {
                    MovieListRoutes(
                        navigateToMovieDetail = { movieId ->
                            navController.navigate(AppRoutes.MovieDetails(movieId))
                        }
                    )
                }

                composable<AppRoutes.MovieDetails> {
                    MovieDetailRoute(
                        onBackClick = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}
