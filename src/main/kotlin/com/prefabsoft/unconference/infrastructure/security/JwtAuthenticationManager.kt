package com.prefabsoft.unconference.infrastructure.security

import com.prefabsoft.unconference.adapter.outbound.security.JwtService
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authentication.ReactiveAuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono

@Component
class JwtAuthenticationManager(private val jwtService: JwtService) : ReactiveAuthenticationManager {

    override fun authenticate(authentication: Authentication): Mono<Authentication> {
        val token = authentication.credentials.toString()
        return try {
            val userId = jwtService.extractUserId(token)
            val auth = UsernamePasswordAuthenticationToken(
                userId,
                token,
                listOf(SimpleGrantedAuthority("ROLE_USER")),
            )
            Mono.just(auth)
        } catch (e: Exception) {
            Mono.error(BadCredentialsException("Invalid or expired JWT token", e))
        }
    }
}
