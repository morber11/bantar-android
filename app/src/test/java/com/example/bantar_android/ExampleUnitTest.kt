package com.example.bantar_android

import org.junit.Assert.assertTrue
import org.junit.Test

class AppConfigTest {
    @Test
    fun baseUrl_isHttps() {
        assertTrue(BuildConfig.BASE_URL.startsWith("https://"))
    }
}