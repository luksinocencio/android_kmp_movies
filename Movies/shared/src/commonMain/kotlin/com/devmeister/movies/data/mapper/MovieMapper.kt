package com.devmeister.movies.data.mapper

import com.devmeister.movies.data.network.IMAGE_BASE_URL
import com.devmeister.movies.data.network.model.CastMemberResponse
import com.devmeister.movies.data.network.model.MovieResponse
import com.devmeister.movies.domain.model.ImageSize
import com.devmeister.movies.domain.model.Movie
import com.devmeister.movies.utils.formatRating
import kotlin.math.roundToInt

fun MovieResponse.toModel(
    castMembersResponse: List<CastMemberResponse>? = null,
    imageSize: ImageSize = ImageSize.SMALL,
    movieTrailerYoutubeKey: String? = null
) = Movie(
    id = this.id,
    title = this.title,
    overview = this.overview,
    posterUrl = "$IMAGE_BASE_URL/${imageSize.size}/${this.posterPath}",
    genres = this.genres?.map { it.toModel() },
    year = this.getYearFromReleaseDate(),
    duration = this.getDurationInHoursAndMinutes(),
    rating = this.voteAverage.formatRating(),
    castMembers = castMembersResponse
        ?.filter { it.department == "Acting" }
        ?.take(20)
        ?.map { it.toModel() },
    movieTrailerYoutubeKey = movieTrailerYoutubeKey
)

private fun MovieResponse.getYearFromReleaseDate(): Int {
    return this.releaseDate.year
}

private fun MovieResponse.getDurationInHoursAndMinutes(): String? {
    return this.runtime?.let { runtimeMinutes ->
        val hours = runtimeMinutes / 60
        val minutes = runtimeMinutes % 60

        buildString {
            if (hours > 0) {
                append("${hours}h")
            }

            append("${minutes}min")
        }
    }
}