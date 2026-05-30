package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.exception.UserAlreadyExistsException
import com.prefabsoft.unconference.application.port.inbound.RegisterUserCommand
import com.prefabsoft.unconference.application.port.inbound.RegisterUserPort
import com.prefabsoft.unconference.application.port.outbound.PasswordHasherPort
import com.prefabsoft.unconference.application.port.outbound.UserRepositoryPort
import com.prefabsoft.unconference.domain.model.Email
import com.prefabsoft.unconference.domain.model.User
import com.prefabsoft.unconference.domain.model.UserId
import org.springframework.stereotype.Service

@Service
class RegisterUserUseCase(
    private val userRepository: UserRepositoryPort,
    private val passwordHasher: PasswordHasherPort,
) : RegisterUserPort {

    override fun register(command: RegisterUserCommand): User {
        val email = Email(command.email)
        if (userRepository.existsByEmail(email)) throw UserAlreadyExistsException(command.email)
        val user = User(
            id = UserId.new(),
            email = email,
            passwordHash = passwordHasher.hash(command.password),
            name = command.name,
        )
        return userRepository.save(user)
    }
}
