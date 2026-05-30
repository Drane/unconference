package com.prefabsoft.unconference.application.exception

sealed class ApplicationException(message: String) : RuntimeException(message)

class UserAlreadyExistsException(email: String) : ApplicationException("User already exists: $email")
class InvalidCredentialsException : ApplicationException("Invalid email or password")
class UnconferenceNotFoundException(id: String) : ApplicationException("Unconference not found: $id")
class AlreadyJoinedException(userId: String, unconferenceId: String) :
    ApplicationException("User $userId already joined unconference $unconferenceId")
