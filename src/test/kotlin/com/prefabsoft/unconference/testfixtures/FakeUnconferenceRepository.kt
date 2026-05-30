package com.prefabsoft.unconference.testfixtures

import com.prefabsoft.unconference.application.port.outbound.UnconferenceRepositoryPort
import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UnconferenceId

class FakeUnconferenceRepository : UnconferenceRepositoryPort {
    private val store = mutableMapOf<UnconferenceId, Unconference>()

    override fun save(unconference: Unconference): Unconference = unconference.also { store[it.id] = it }
    override fun findById(id: UnconferenceId): Unconference? = store[id]
    override fun findAll(): List<Unconference> = store.values.toList()
}
