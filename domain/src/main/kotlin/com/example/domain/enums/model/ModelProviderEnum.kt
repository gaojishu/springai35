package com.example.domain.enums.model

import com.example.domain.dto.ValueLabel

enum class ModelProviderEnum(val value: String, val description: String) {
    QWEN("qwen","千问"),
    OPENAI("openai","openai"),
    GEMINI("gemini","谷歌");

    companion object {
        private val map = ModelProviderEnum.entries.associateBy { it.value }

        fun fromValue(value: String): ModelProviderEnum {
            return map[value] ?: QWEN
        }

        fun getAllValueLabel(): List<ValueLabel<String>> {
            return ModelProviderEnum.entries.map {
                ValueLabel(it.name, it.description)
            }
        }

    }
}