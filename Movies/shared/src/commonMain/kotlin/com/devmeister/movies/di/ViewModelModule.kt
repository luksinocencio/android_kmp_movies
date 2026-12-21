package com.devmeister.movies.di

import com.devmeister.movies.ui.moviedetail.MovieDetailViewModel
import com.devmeister.movies.ui.movies.MoviesListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { MoviesListViewModel(get()) }
    viewModel { MovieDetailViewModel(get(), get()) }
}