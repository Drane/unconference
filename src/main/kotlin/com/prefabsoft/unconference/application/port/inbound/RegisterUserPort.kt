package com.prefabsoft.unconference.application.port.inbound

import com.prefabsoft.unconference.domain.model.User

data class RegisterUserCommand(val email: String, val password: String, val name: String)

interface RegisterUserPort {
    fun register(command: RegisterUserCommand): User
}
