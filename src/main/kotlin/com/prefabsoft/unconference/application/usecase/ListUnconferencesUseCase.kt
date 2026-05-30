package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.port.inbound.ListUnconferencesPort
import com.prefabsoft.unconference.application.port.outbound.UnconferenceRepositoryPort
import com.prefabsoft.unconference.domain.model.Unconference
import org.springframework.stereotype.Service

@Service
class ListUnconferencesUseCase(
    private val unconferenceRepository: UnconferenceRepositoryPort,
) : ListUnconferencesPort {

    override fun listAll(): List<Unconference> = unconferenceRepository.findAll()
}
