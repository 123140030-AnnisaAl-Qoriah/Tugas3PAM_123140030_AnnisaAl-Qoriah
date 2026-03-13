package com.example.tugas3pam_123140030

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform