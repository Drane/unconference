package com.prefabsoft.unconference.application.port.outbound

interface PasswordHasherPort {
    fun hash(plaintext: String): String
    fun verify(plaintext: String, hash: String): Boolean
}
