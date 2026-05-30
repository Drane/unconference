package com.prefabsoft.unconference.application.usecase

import com.prefabsoft.unconference.application.exception.AlreadyJoinedException
import com.prefabsoft.unconference.application.exception.UnconferenceNotFoundException
import com.prefabsoft.unconference.application.port.inbound.JoinUnconferencePort
import com.prefabsoft.unconference.application.port.outbound.UnconferenceRepositoryPort
import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UnconferenceId
import com.prefabsoft.unconference.domain.model.UserId
import org.springframework.stereotype.Service

@Service
class JoinUnconferenceUseCase(
    private val unconferenceRepository: UnconferenceRepositoryPort,
) : JoinUnconferencePort {

    override fun join(unconferenceId: UnconferenceId, userId: UserId): Unconference {
        val unconference = unconferenceRepository.findById(unconferenceId)
            ?: throw UnconferenceNotFoundException(unconferenceId.value.toString())
        if (userId in unconference.participantIds) {
            throw AlreadyJoinedException(userId.value.toString(), unconferenceId.value.toString())
        }
        return unconferenceRepository.save(unconference.join(userId))
    }
}
