package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.port.inbound.CreateUnconferenceCommand
import com.prefabsoft.unconference.domain.model.UserId
import com.prefabsoft.unconference.testfixtures.FakeUnconferenceRepository
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import java.time.Instant
import kotlin.test.assertEquals

class ListUnconferencesUseCaseTest {

    private lateinit var repository: FakeUnconferenceRepository
    private lateinit var listUseCase: ListUnconferencesUseCase
    private lateinit var createUseCase: CreateUnconferenceUseCase

    @BeforeEach
    fun setUp() {
        repository = FakeUnconferenceRepository()
        listUseCase = ListUnconferencesUseCase(repository)
        createUseCase = CreateUnconferenceUseCase(repository)
    }

    private fun createSession(title: String) = createUseCase.create(
        CreateUnconferenceCommand(
            title = title,
            description = "Description",
            scheduledAt = Instant.parse("2026-06-01T10:00:00Z"),
            room = "Room A",
            organizerId = UserId.new(),
        )
    )

    @Nested
    inner class `listAll` {

        @Test
        fun `returns an empty list when no sessions have been scheduled`() {
            assertEquals(emptyList(), listUseCase.listAll())
        }

        @Test
        fun `returns all scheduled sessions`() {
            createSession("Session A")
            createSession("Session B")
            assertEquals(2, listUseCase.listAll().size)
        }
    }
}
