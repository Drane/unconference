package com.prefabsoft.unconference.application.port.inbound

data class AuthenticateUserCommand(val email: String, val password: String)
data class AuthToken(val token: String)

interface AuthenticateUserPort {
    fun authenticate(command: AuthenticateUserCommand): AuthToken
}
