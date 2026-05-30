package com.prefabsoft.unconference.application.port.inbound

import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UnconferenceId
import com.prefabsoft.unconference.domain.model.UserId

interface JoinUnconferencePort {
    fun join(unconferenceId: UnconferenceId, userId: UserId): Unconference
}
