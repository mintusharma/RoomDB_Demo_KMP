package com.geekdroid.roomdb_demo_kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform