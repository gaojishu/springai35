package com.example.domain.repo

import com.example.domain.model.ModelModel
import java.util.UUID

interface AiModelRepo {
    fun findById(id: UUID): ModelModel?
}