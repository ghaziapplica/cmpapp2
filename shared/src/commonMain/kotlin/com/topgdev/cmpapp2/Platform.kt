package com.topgdev.cmpapp2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform