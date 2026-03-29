package com.example.ai.agent.dto.res.model

import com.example.ai.agent.dto.res.BaseRes

data class ModelRes(
    val name: String,
    val provider: String,
    val type: String,
    val code: String,
): BaseRes()
