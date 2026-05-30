package com.prefabsoft.unconference.application.port.inbound

import com.prefabsoft.unconference.domain.model.Unconference

interface ListUnconferencesPort {
    fun listAll(): List<Unconference>
}
