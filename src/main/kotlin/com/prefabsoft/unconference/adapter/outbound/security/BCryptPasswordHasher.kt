package com.prefabsoft.unconference.adapter.outbound.security

import com.prefabsoft.unconference.application.port.outbound.PasswordHasherPort
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Component

@Component
class BCryptPasswordHasher : PasswordHasherPort {

    private val encoder = BCryptPasswordEncoder()

    override fun hash(plaintext: String): String = encoder.encode(plaintext) ?: error("BCrypt encoding failed")

    override fun verify(plaintext: String, hash: String): Boolean = encoder.matches(plaintext, hash)
}
