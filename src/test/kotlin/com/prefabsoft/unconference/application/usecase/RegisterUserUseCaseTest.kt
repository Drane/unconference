package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.exception.UserAlreadyExistsException
import com.prefabsoft.unconference.application.port.inbound.RegisterUserCommand
import com.prefabsoft.unconference.testfixtures.FakePasswordHasher
import com.prefabsoft.unconference.testfixtures.FakeUserRepository
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull

class RegisterUserUseCaseTest {

    private lateinit var userRepository: FakeUserRepository
    private lateinit var useCase: RegisterUserUseCase

    @BeforeEach
    fun setUp() {
        userRepository = FakeUserRepository()
        useCase = RegisterUserUseCase(userRepository, FakePasswordHasher())
    }

    @Nested
    inner class `register` {

        @Test
        fun `persists and returns the new user`() {
            val user = useCase.register(RegisterUserCommand("alice@example.com", "secret", "Alice"))
            assertEquals("alice@example.com", user.email.value)
            assertEquals("Alice", user.name)
            assertNotNull(user.id)
            assertEquals(user, userRepository.findById(user.id))
        }

        @Test
        fun `stores a hashed password, not the plaintext`() {
            val user = useCase.register(RegisterUserCommand("alice@example.com", "secret", "Alice"))
            assertEquals("hashed:secret", user.passwordHash)
        }

        @Test
        fun `throws UserAlreadyExistsException when email is already taken`() {
            useCase.register(RegisterUserCommand("alice@example.com", "secret", "Alice"))
            assertFailsWith<UserAlreadyExistsException> {
                useCase.register(RegisterUserCommand("alice@example.com", "other", "Other"))
            }
        }
    }
}
