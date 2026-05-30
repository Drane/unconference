package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.exception.InvalidCredentialsException
import com.prefabsoft.unconference.application.port.inbound.AuthenticateUserCommand
import com.prefabsoft.unconference.application.port.inbound.RegisterUserCommand
import com.prefabsoft.unconference.testfixtures.FakePasswordHasher
import com.prefabsoft.unconference.testfixtures.FakeTokenGenerator
import com.prefabsoft.unconference.testfixtures.FakeUserRepository
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull

class AuthenticateUserUseCaseTest {

    private lateinit var userRepository: FakeUserRepository
    private lateinit var passwordHasher: FakePasswordHasher
    private lateinit var useCase: AuthenticateUserUseCase

    @BeforeEach
    fun setUp() {
        userRepository = FakeUserRepository()
        passwordHasher = FakePasswordHasher()
        useCase = AuthenticateUserUseCase(userRepository, passwordHasher, FakeTokenGenerator())
        RegisterUserUseCase(userRepository, passwordHasher)
            .register(RegisterUserCommand("alice@example.com", "secret", "Alice"))
    }

    @Nested
    inner class `authenticate` {

        @Test
        fun `returns a token for valid credentials`() {
            val result = useCase.authenticate(AuthenticateUserCommand("alice@example.com", "secret"))
            assertNotNull(result.token)
        }

        @Test
        fun `throws InvalidCredentialsException for an unknown email`() {
            assertFailsWith<InvalidCredentialsException> {
                useCase.authenticate(AuthenticateUserCommand("nobody@example.com", "secret"))
            }
        }

        @Test
        fun `throws InvalidCredentialsException for a wrong password`() {
            assertFailsWith<InvalidCredentialsException> {
                useCase.authenticate(AuthenticateUserCommand("alice@example.com", "wrong"))
            }
        }
    }
}
