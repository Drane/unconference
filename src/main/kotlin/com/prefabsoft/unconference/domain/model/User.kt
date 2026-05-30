package com.prefabsoft.unconference.domain.model

import java.util.UUID

@JvmInline
value class UserId(val value: UUID) {
    companion object {
        fun new() = UserId(UUID.randomUUID())
    }
}

@JvmInline
value class Email(val value: String)

data class User(
    val id: UserId,
    val email: Email,
    val passwordHash: String,
    val name: String,
)
