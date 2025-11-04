package com.restapi.spring.boot.kotlin.example.utils.components

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.core.env.Environment
import org.springframework.stereotype.Component

@Component
class Startup(
    private val env: Environment,
    @Value("\${app.cors.origins:unknown}") private val origins: String
) {

    @EventListener(ApplicationReadyEvent::class)
    fun onReady() {
        val port = env.getProperty("local.server.port") ?: env.getProperty("server.port", "8080")
        val profiles = env.activeProfiles.ifEmpty { arrayOf("default") }.joinToString(", ")

        println("────────────────────────────────────────────")
        println("🚀 Spring Boot Application Started Successfully!")
        println("🌐 Server Port     : $port")
        println("🧩 Active Profiles : $profiles")
        println("🔗 CORS Origins    : $origins")
        println("────────────────────────────────────────────")
    }
}