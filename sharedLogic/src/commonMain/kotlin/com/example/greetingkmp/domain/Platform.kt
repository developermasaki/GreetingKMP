package com.example.greetingkmp.domain

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
