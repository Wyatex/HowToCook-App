package com.wyatex.how_to_cook

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform