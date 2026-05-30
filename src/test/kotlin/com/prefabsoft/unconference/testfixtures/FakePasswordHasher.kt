package com.prefabsoft.unconference.testfixtures

import com.prefabsoft.unconference.application.port.outbound.PasswordHasherPort

class FakePasswordHasher : PasswordHasherPort {
    override fun hash(plaintext: String): String = "hashed:$plaintext"
    override fun verify(plaintext: String, hash: String): Boolean = hash == "hashed:$plaintext"
}
