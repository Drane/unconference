package com.prefabsoft.unconference.adapter.inbound.rest

import com.prefabsoft.unconference.adapter.inbound.rest.dto.LoginRequest
import com.prefabsoft.unconference.adapter.inbound.rest.dto.LoginResponse
import com.prefabsoft.unconference.adapter.inbound.rest.dto.RegisterRequest
import com.prefabsoft.unconference.adapter.inbound.rest.dto.RegisterResponse
import com.prefabsoft.unconference.application.port.inbound.AuthenticateUserCommand
import com.prefabsoft.unconference.application.port.inbound.AuthenticateUserPort
import com.prefabsoft.unconference.application.port.inbound.RegisterUserCommand
import com.prefabsoft.unconference.application.port.inbound.RegisterUserPort
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Auth", description = "Register and log in")
@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val registerUserPort: RegisterUserPort,
    private val authenticateUserPort: AuthenticateUserPort,
) {

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    fun register(@RequestBody request: RegisterRequest): RegisterResponse {
        val user = registerUserPort.register(
            RegisterUserCommand(
                email = request.email,
                password = request.password,
                name = request.name,
            )
        )
        return RegisterResponse(
            id = user.id.value.toString(),
            email = user.email.value,
            name = user.name,
        )
    }

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): LoginResponse {
        val token = authenticateUserPort.authenticate(
            AuthenticateUserCommand(email = request.email, password = request.password)
        )
        return LoginResponse(token = token.token)
    }
}
