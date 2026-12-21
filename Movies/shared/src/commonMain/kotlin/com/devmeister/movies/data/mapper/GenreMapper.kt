package com.devmeister.movies.data.mapper

import com.devmeister.movies.data.network.model.GenreResponse
import com.devmeister.movies.domain.model.Genre

fun GenreResponse.toModel() = Genre(
    id = this.id,
    name = this.name
)