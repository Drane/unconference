package com.prefabsoft.unconference.testfixtures

import com.prefabsoft.unconference.application.port.outbound.TokenGeneratorPort
import com.prefabsoft.unconference.domain.model.UserId

class FakeTokenGenerator : TokenGeneratorPort {
    override fun generate(userId: UserId): String = "token:${userId.value}"
}
