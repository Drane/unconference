package com.prefabsoft.unconference.application.port.outbound

import com.prefabsoft.unconference.domain.model.Email
import com.prefabsoft.unconference.domain.model.User
import com.prefabsoft.unconference.domain.model.UserId

interface UserRepositoryPort {
    fun save(user: User): User
    fun findByEmail(email: Email): User?
    fun findById(id: UserId): User?
    fun existsByEmail(email: Email): Boolean
}
