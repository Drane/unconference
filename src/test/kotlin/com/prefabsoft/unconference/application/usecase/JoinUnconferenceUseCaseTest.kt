package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.exception.AlreadyJoinedException
import com.prefabsoft.unconference.application.exception.UnconferenceNotFoundException
import com.prefabsoft.unconference.application.port.inbound.CreateUnconferenceCommand
import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UnconferenceId
import com.prefabsoft.unconference.domain.model.UserId
import com.prefabsoft.unconference.testfixtures.FakeUnconferenceRepository
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import java.time.Instant
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class JoinUnconferenceUseCaseTest {

    private lateinit var repository: FakeUnconferenceRepository
    private lateinit var joinUseCase: JoinUnconferenceUseCase
    private val organizerId = UserId.new()
    private lateinit var unconference: Unconference

    @BeforeEach
    fun setUp() {
        repository = FakeUnconferenceRepository()
        joinUseCase = JoinUnconferenceUseCase(repository)
        unconference = CreateUnconferenceUseCase(repository).create(
            CreateUnconferenceCommand(
                title = "TDD Workshop",
                description = "Learn TDD",
                scheduledAt = Instant.parse("2026-06-01T10:00:00Z"),
                room = "Room B",
                organizerId = organizerId,
            )
        )
    }

    @Nested
    inner class `join` {

        @Test
        fun `adds the user to participants and returns the updated unconference`() {
            val newcomer = UserId.new()
            val result = joinUseCase.join(unconference.id, newcomer)
            assertTrue(newcomer in result.participantIds)
        }

        @Test
        fun `throws UnconferenceNotFoundException for an unknown unconference id`() {
            assertFailsWith<UnconferenceNotFoundException> {
                joinUseCase.join(UnconferenceId.new(), UserId.new())
            }
        }

        @Test
        fun `throws AlreadyJoinedException when the user has already joined`() {
            val newcomer = UserId.new()
            joinUseCase.join(unconference.id, newcomer)
            assertFailsWith<AlreadyJoinedException> {
                joinUseCase.join(unconference.id, newcomer)
            }
        }
    }
}
