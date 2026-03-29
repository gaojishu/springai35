package com.example.infrastructure.factory.chat.impl

import com.example.domain.enums.model.ModelProviderEnum
import com.example.domain.model.ModelModel
import com.example.infrastructure.factory.chat.ChatModelBuilder
import org.springframework.ai.chat.model.ChatModel
import org.springframework.ai.openai.OpenAiChatModel
import org.springframework.ai.openai.OpenAiChatOptions
import org.springframework.ai.openai.api.OpenAiApi
import org.springframework.stereotype.Component
import org.springframework.util.LinkedMultiValueMap
import org.springframework.web.client.DefaultResponseErrorHandler
import org.springframework.web.client.RestClient
import org.springframework.web.reactive.function.client.WebClient

@Component
class QwenChatModelBuilderImpl : ChatModelBuilder {
    override fun supports(provider: ModelProviderEnum) = provider == ModelProviderEnum.QWEN

    override fun build(model: ModelModel): ChatModel {
        val api = OpenAiApi(
            model.baseUrl,
            { model.apiKey },
            LinkedMultiValueMap<String, String>().apply {
                add("Authorization", "Bearer ${model.apiKey}")
            },
            "/chat/completions",
            "/embeddings",
            RestClient.builder(),
            WebClient.builder(),
            DefaultResponseErrorHandler()
        )
        // 创建配置选项并指定模型名称
        val options = OpenAiChatOptions.builder()
            .model(model.code) //
            .temperature(0.7)       //
            .build()

        return OpenAiChatModel.builder()
            .openAiApi(api)
            .defaultOptions(options)
            .build()
    }
}