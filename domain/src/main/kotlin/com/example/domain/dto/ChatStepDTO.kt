package com.example.domain.dto

import com.example.domain.enums.StepTypeEnum

data class ChatStepDTO(
    val type: StepTypeEnum,
    val content: String
)

