package com.example.domain.model

import com.example.domain.enums.model.ModelIsEnabledEnum
import com.example.domain.enums.model.ModelProviderEnum
import com.example.domain.enums.model.ModelTypeEnum
import java.time.LocalDateTime
import java.util.UUID

/**
 * AI模型配置（领域实体）
 */
class ModelModel(

    val id: UUID,

    var name: String,

    /**
     * 提供商：qwen / openai / gemini
     */
    var provider: ModelProviderEnum,

    /**
     * 模型编码：qwen-plus / gpt-4o / gemini-pro
     */
    var type: ModelTypeEnum,

    /**
     * 模型编码：qwen-plus / gpt-4o / gemini-pro
     */
    var code: String,

    /**
     * API地址（支持兼容OpenAI协议）
     */
    var baseUrl: String,

    /**
     * API Key（敏感信息，建议加密存储）
     */
    var apiKey: String,

    /**
     * 是否启用
     */
    var isEnabled: ModelIsEnabledEnum,

    /**
     * 优先级（用于路由）
     */
    var priority: Int = 0,

    /**
     * 版本号（乐观锁）
     */
    var version: Long = 0,

    val createdAt: LocalDateTime = LocalDateTime.now(),

    var updatedAt: LocalDateTime = LocalDateTime.now()
)