package com.josemartinez.tokiro

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
