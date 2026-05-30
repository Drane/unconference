package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.exception.InvalidCredentialsException
import com.prefabsoft.unconference.application.port.inbound.AuthToken
import com.prefabsoft.unconference.application.port.inbound.AuthenticateUserCommand
import com.prefabsoft.unconference.application.port.inbound.AuthenticateUserPort
import com.prefabsoft.unconference.application.port.outbound.PasswordHasherPort
import com.prefabsoft.unconference.application.port.outbound.TokenGeneratorPort
import com.prefabsoft.unconference.application.port.outbound.UserRepositoryPort
import com.prefabsoft.unconference.domain.model.Email
import org.springframework.stereotype.Service

@Service
class AuthenticateUserUseCase(
    private val userRepository: UserRepositoryPort,
    private val passwordHasher: PasswordHasherPort,
    private val tokenGenerator: TokenGeneratorPort,
) : AuthenticateUserPort {

    override fun authenticate(command: AuthenticateUserCommand): AuthToken {
        val user = userRepository.findByEmail(Email(command.email))
            ?: throw InvalidCredentialsException()
        if (!passwordHasher.verify(command.password, user.passwordHash)) throw InvalidCredentialsException()
        return AuthToken(tokenGenerator.generate(user.id))
    }
}
