package com.prefabsoft.unconference.adapter.outbound.persistence

import com.prefabsoft.unconference.application.port.outbound.UserRepositoryPort
import com.prefabsoft.unconference.domain.model.Email
import com.prefabsoft.unconference.domain.model.User
import com.prefabsoft.unconference.domain.model.UserId
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryUserRepository : UserRepositoryPort {

    private val store = ConcurrentHashMap<UserId, User>()

    override fun save(user: User): User = user.also { store[it.id] = it }

    override fun findByEmail(email: Email): User? = store.values.find { it.email == email }

    override fun findById(id: UserId): User? = store[id]

    override fun existsByEmail(email: Email): Boolean = store.values.any { it.email == email }
}
