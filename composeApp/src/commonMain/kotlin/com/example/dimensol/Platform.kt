package com.example.dimensol

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform