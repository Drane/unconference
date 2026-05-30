package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.port.inbound.CreateUnconferenceCommand
import com.prefabsoft.unconference.application.port.inbound.CreateUnconferencePort
import com.prefabsoft.unconference.application.port.outbound.UnconferenceRepositoryPort
import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UnconferenceId
import org.springframework.stereotype.Service

@Service
class CreateUnconferenceUseCase(
    private val unconferenceRepository: UnconferenceRepositoryPort,
) : CreateUnconferencePort {

    override fun create(command: CreateUnconferenceCommand): Unconference {
        val unconference = Unconference(
            id = UnconferenceId.new(),
            title = command.title,
            description = command.description,
            scheduledAt = command.scheduledAt,
            room = command.room,
            organizerId = command.organizerId,
            participantIds = setOf(command.organizerId),
        )
        return unconferenceRepository.save(unconference)
    }
}
