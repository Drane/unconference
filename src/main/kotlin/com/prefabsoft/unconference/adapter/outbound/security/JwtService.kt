package com.prefabsoft.unconference.adapter.outbound.security

import com.prefabsoft.unconference.application.port.outbound.TokenGeneratorPort
import com.prefabsoft.unconference.domain.model.UserId
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.Date
import java.util.UUID
import javax.crypto.SecretKey

@Service
class JwtService(
    @Value("\${jwt.secret}") private val secret: String,
    @Value("\${jwt.expiration}") private val expirationMs: Long,
) : TokenGeneratorPort {

    private val key: SecretKey by lazy {
        Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret))
    }

    override fun generate(userId: UserId): String =
        Jwts.builder()
            .subject(userId.value.toString())
            .issuedAt(Date())
            .expiration(Date(System.currentTimeMillis() + expirationMs))
            .signWith(key)
            .compact()

    fun extractUserId(token: String): UserId =
        Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
            .payload
            .subject
            .let { UserId(UUID.fromString(it)) }
}
