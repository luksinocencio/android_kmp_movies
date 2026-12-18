package com.devmeister.movies.di

import com.devmeister.movies.data.repository.MoviesRepository
import org.koin.dsl.module

val dataModule = module {
    factory { MoviesRepository(get()) }
}