package com.devmeister.movies.domain.model

data class MovieSection(
    val sectionType: SectionType,
    val movies: List<Movie>
) {
    enum class SectionType {

    }
}