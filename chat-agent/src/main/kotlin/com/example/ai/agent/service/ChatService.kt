package com.example.ai.agent.service

import com.example.ai.agent.dto.req.chat.ChatStreamReq
import com.example.ai.agent.dto.res.chat.ChatStepRes
import com.example.domain.enums.StepTypeEnum
import com.example.infrastructure.factory.chat.ModelFactory
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.DSLContext
import org.springframework.ai.chat.messages.SystemMessage
import org.springframework.ai.chat.messages.UserMessage
import org.springframework.ai.chat.model.ChatModel
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.http.codec.ServerSentEvent
import org.springframework.stereotype.Service
import reactor.core.publisher.Flux

@Service
class ChatService(
    private val dsl: DSLContext,
    private val modelFactory: ModelFactory,
    private val objectMapper: ObjectMapper,
    private val modelService: ModelService
) {
    fun stream(req: ChatStreamReq): Flux<ServerSentEvent<String>> {
        val message = req.message
        val systemInstructions = """
        AI漫剧剧本创作专家。
        默认以【简体中文】进行回复。
        如果你需要思考，思考过程也请使用中文。
    """.trimIndent()

        // 1. 系统角色定义 (System Prompt)
        val systemMessage = SystemMessage(systemInstructions)
        val userMessage = UserMessage(message)

        // 3. 构建 Prompt 对象
        val prompt = Prompt(listOf(systemMessage, userMessage))

        // 模型配置
        val modelConfig = modelService.selectByCode(req.modelCode)

        val chatModel: ChatModel = modelFactory.create(modelConfig)

        return chatModel.stream(prompt)
            .filter { resp ->
                val msg = resp.result.output
                val text = msg.text
                val reasoning = msg.metadata["reasoningContent"] as? String

                text?.isNotBlank() == true || reasoning?.isNotBlank() == true
            }
            .map {
                val generation = it.result
                val assistantMessage = generation.output

                val text = assistantMessage.text ?: ""

                val reasoning = assistantMessage.metadata["reasoningContent"] as? String ?: ""

                when {
                    reasoning.isNotBlank() ->
                        ChatStepRes(StepTypeEnum.REASONING, reasoning)

                    text.isNotBlank() ->
                        ChatStepRes(StepTypeEnum.CONTENT, text)

                    else -> null
                }
            }
            .map { objectMapper.writeValueAsString(it) }
            .map {
                ServerSentEvent.builder(it).build()
            }
    }

}