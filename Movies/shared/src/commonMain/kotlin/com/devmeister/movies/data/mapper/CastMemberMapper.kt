package com.devmeister.movies.data.mapper

import com.devmeister.movies.data.network.IMAGE_SMALL_BASE_URL
import com.devmeister.movies.data.network.model.CastMemberResponse
import com.devmeister.movies.domain.model.CastMember

fun CastMemberResponse.toModel() = CastMember(
    id = this.id,
    name = this.name,
    mainRole = this.department,
    character = this.character,
    profileUrl = "$IMAGE_SMALL_BASE_URL/${this.profilePath}"
)