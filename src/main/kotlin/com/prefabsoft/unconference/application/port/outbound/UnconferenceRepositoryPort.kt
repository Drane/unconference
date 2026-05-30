package com.prefabsoft.unconference.application.port.outbound

import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UnconferenceId

interface UnconferenceRepositoryPort {
    fun save(unconference: Unconference): Unconference
    fun findById(id: UnconferenceId): Unconference?
    fun findAll(): List<Unconference>
}
