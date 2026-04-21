package com.example.app.backend.security

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.security.jwt")
data class JwtProperties(
    val issuer: String,
    val secret: String,
    val accessTokenExpiration: String,
)
