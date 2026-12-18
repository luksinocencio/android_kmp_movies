package com.devmeister.movies.di

import com.devmeister.movies.data.network.KtorClient
import org.koin.dsl.module

val networkModule = module {
    single { KtorClient() }
}