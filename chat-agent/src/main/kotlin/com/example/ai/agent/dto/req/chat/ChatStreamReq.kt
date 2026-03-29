package com.example.ai.agent.dto.req.chat

data class ChatStreamReq (
    val chatId: String? = null,
    val modelCode: String,
    val message: String,
    val systemMessage: String? = null,
)