package com.example.ai.agent.dto.res.chat

import com.example.domain.enums.StepTypeEnum

data class ChatStepRes(
    val type: StepTypeEnum,
    val content: String
)

