package com.prefabsoft.unconference.adapter.inbound.rest

import com.prefabsoft.unconference.adapter.inbound.rest.dto.CreateUnconferenceRequest
import com.prefabsoft.unconference.adapter.inbound.rest.dto.UnconferenceResponse
import com.prefabsoft.unconference.application.port.inbound.CreateUnconferenceCommand
import com.prefabsoft.unconference.application.port.inbound.CreateUnconferencePort
import com.prefabsoft.unconference.application.port.inbound.JoinUnconferencePort
import com.prefabsoft.unconference.application.port.inbound.ListUnconferencesPort
import com.prefabsoft.unconference.domain.model.Unconference
import com.prefabsoft.unconference.domain.model.UnconferenceId
import com.prefabsoft.unconference.domain.model.UserId
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@Tag(name = "Unconferences", description = "Schedule and join unconference sessions")
@SecurityRequirement(name = "bearer")
@RestController
@RequestMapping("/api/unconferences")
class UnconferenceController(
    private val listUnconferencesPort: ListUnconferencesPort,
    private val createUnconferencePort: CreateUnconferencePort,
    private val joinUnconferencePort: JoinUnconferencePort,
) {

    @GetMapping
    fun listAll(): List<UnconferenceResponse> =
        listUnconferencesPort.listAll().map { it.toResponse() }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(
        @RequestBody request: CreateUnconferenceRequest,
        authentication: Authentication,
    ): UnconferenceResponse {
        val userId = authentication.principal as UserId
        return createUnconferencePort.create(
            CreateUnconferenceCommand(
                title = request.title,
                description = request.description,
                scheduledAt = request.scheduledAt,
                room = request.room,
                organizerId = userId,
            )
        ).toResponse()
    }

    @PostMapping("/{id}/join")
    fun join(
        @PathVariable id: UUID,
        authentication: Authentication,
    ): UnconferenceResponse {
        val userId = authentication.principal as UserId
        return joinUnconferencePort.join(UnconferenceId(id), userId).toResponse()
    }

    private fun Unconference.toResponse() = UnconferenceResponse(
        id = id.value.toString(),
        title = title,
        description = description,
        scheduledAt = scheduledAt,
        room = room,
        organizerId = organizerId.value.toString(),
        participantCount = participantIds.size,
    )
}
