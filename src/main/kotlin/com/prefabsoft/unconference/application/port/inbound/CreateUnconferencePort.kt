package com.prefabsoft.unconference.application.port.inbound

import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UserId
import java.time.Instant

data class CreateUnconferenceCommand(
    val title: String,
    val description: String,
    val scheduledAt: Instant,
    val room: String,
    val organizerId: UserId,
)

interface CreateUnconferencePort {
    fun create(command: CreateUnconferenceCommand): Unconference
}
