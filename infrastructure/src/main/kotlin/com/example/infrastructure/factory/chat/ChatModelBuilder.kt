package com.example.infrastructure.factory.chat

import com.example.domain.enums.model.ModelProviderEnum
import com.example.domain.model.ModelModel
import org.springframework.ai.chat.model.ChatModel

interface ChatModelBuilder {
    fun supports(provider: ModelProviderEnum): Boolean
    fun build(model: ModelModel): ChatModel
}

interface ModelProvider {
    fun create(model: ModelModel): ChatModel
}