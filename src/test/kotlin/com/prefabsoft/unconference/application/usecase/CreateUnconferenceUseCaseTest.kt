package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.port.inbound.CreateUnconferenceCommand
import com.prefabsoft.unconference.domain.model.UserId
import com.prefabsoft.unconference.testfixtures.FakeUnconferenceRepository
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import java.time.Instant
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class CreateUnconferenceUseCaseTest {

    private lateinit var repository: FakeUnconferenceRepository
    private lateinit var useCase: CreateUnconferenceUseCase

    @BeforeEach
    fun setUp() {
        repository = FakeUnconferenceRepository()
        useCase = CreateUnconferenceUseCase(repository)
    }

    @Nested
    inner class `create` {

        private val organizerId = UserId.new()
        private val scheduledAt = Instant.parse("2026-06-01T14:00:00Z")

        private fun command() = CreateUnconferenceCommand(
            title = "Event Storming",
            description = "Collaborative modelling",
            scheduledAt = scheduledAt,
            room = "Room A",
            organizerId = organizerId,
        )

        @Test
        fun `persists and returns the unconference with all provided fields`() {
            val result = useCase.create(command())
            assertNotNull(result.id)
            assertEquals("Event Storming", result.title)
            assertEquals("Collaborative modelling", result.description)
            assertEquals(scheduledAt, result.scheduledAt)
            assertEquals("Room A", result.room)
            assertEquals(organizerId, result.organizerId)
        }

        @Test
        fun `automatically adds the organizer to participants`() {
            val result = useCase.create(command())
            assertTrue(organizerId in result.participantIds)
        }
    }
}
