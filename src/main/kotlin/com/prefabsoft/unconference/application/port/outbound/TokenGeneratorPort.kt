package com.prefabsoft.unconference.application.port.outbound

import com.prefabsoft.unconference.domain.model.UserId

interface TokenGeneratorPort {
    fun generate(userId: UserId): String
}
