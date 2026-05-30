package com.prefabsoft.unconference.adapter.outbound.persistence

import com.prefabsoft.unconference.application.port.outbound.UnconferenceRepositoryPort
import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UnconferenceId
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryUnconferenceRepository : UnconferenceRepositoryPort {

    private val store = ConcurrentHashMap<UnconferenceId, Unconference>()

    override fun save(unconference: Unconference): Unconference = unconference.also { store[it.id] = it }

    override fun findById(id: UnconferenceId): Unconference? = store[id]

    override fun findAll(): List<Unconference> = store.values.toList()
}
