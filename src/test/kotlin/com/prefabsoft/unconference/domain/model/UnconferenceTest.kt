package com.prefabsoft.unconference.domain.model

import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import java.time.Instant
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class UnconferenceTest {

    private val organizerId = UserId.new()

    private fun unconference(participantIds: Set<UserId> = setOf(organizerId)) = Unconference(
        id = UnconferenceId.new(),
        title = "Event Storming",
        description = "Collaborative modelling session",
        scheduledAt = Instant.parse("2026-06-01T14:00:00Z"),
        room = "Room A",
        organizerId = organizerId,
        participantIds = participantIds,
    )

    @Nested
    inner class `join` {

        @Test
        fun `adds the user to participants`() {
            val newcomer = UserId.new()
            val result = unconference().join(newcomer)
            assertTrue(newcomer in result.participantIds)
        }

        @Test
        fun `preserves existing participants`() {
            val existing = UserId.new()
            val newcomer = UserId.new()
            val result = unconference(participantIds = setOf(organizerId, existing)).join(newcomer)
            assertTrue(organizerId in result.participantIds)
            assertTrue(existing in result.participantIds)
            assertTrue(newcomer in result.participantIds)
        }

        @Test
        fun `does not mutate the original`() {
            val newcomer = UserId.new()
            val original = unconference()
            original.join(newcomer)
            assertFalse(newcomer in original.participantIds)
        }
    }
}
