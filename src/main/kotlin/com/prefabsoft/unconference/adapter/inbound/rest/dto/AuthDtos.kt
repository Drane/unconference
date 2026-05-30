package com.prefabsoft.unconference.adapter.inbound.rest.dto

data class RegisterRequest(val email: String, val password: String, val name: String)

data class RegisterResponse(val id: String, val email: String, val name: String)

data class LoginRequest(val email: String, val password: String)

data class LoginResponse(val token: String)
