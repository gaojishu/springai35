package com.example.infrastructure.factory.chat

import com.example.domain.model.ModelModel
import org.springframework.ai.chat.model.ChatModel
import org.springframework.stereotype.Component

@Component
class ModelFactory(
    private val builders: List<ChatModelBuilder>
): ModelProvider {
    override fun create(model: ModelModel): ChatModel {

        return builders.firstOrNull { it.supports(model.provider) }
            ?.build(model)
            ?: throw IllegalArgumentException("Unsupported provider: ${model.provider}")
    }
}