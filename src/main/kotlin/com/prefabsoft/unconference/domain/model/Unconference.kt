package com.prefabsoft.unconference.domain.model

import java.time.Instant
import java.util.UUID

@JvmInline
value class UnconferenceId(val value: UUID) {
    companion object {
        fun new() = UnconferenceId(UUID.randomUUID())
    }
}

data class Unconference(
    val id: UnconferenceId,
    val title: String,
    val description: String,
    val scheduledAt: Instant,
    val room: String,
    val organizerId: UserId,
    val participantIds: Set<UserId> = emptySet(),
) {
    fun join(userId: UserId): Unconference = copy(participantIds = participantIds + userId)
}
