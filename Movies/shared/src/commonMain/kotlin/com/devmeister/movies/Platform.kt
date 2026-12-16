package com.devmeister.movies

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
