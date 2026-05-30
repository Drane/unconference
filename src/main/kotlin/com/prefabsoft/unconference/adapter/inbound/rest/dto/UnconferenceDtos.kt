package com.prefabsoft.unconference.adapter.inbound.rest.dto

import java.time.Instant

data class CreateUnconferenceRequest(
    val title: String,
    val description: String,
    val scheduledAt: Instant,
    val room: String,
)

data class UnconferenceResponse(
    val id: String,
    val title: String,
    val description: String,
    val scheduledAt: Instant,
    val room: String,
    val organizerId: String,
    val participantCount: Int,
)
