package com.example.domain.enums.model

import com.example.domain.dto.ValueLabel

enum class ModelIsEnabledEnum(val value: Boolean, val description: String) {
    ENABLED(true,"启用"),
    DISABLED(false,"禁用");

    companion object {
        private val map = ModelIsEnabledEnum.entries.associateBy { it.value }

        fun fromValue(value: Boolean): ModelIsEnabledEnum {
            return map[value] ?: ENABLED
        }

        fun getAllValueLabel(): List<ValueLabel<String>> {
            return ModelIsEnabledEnum.entries.map {
                ValueLabel(it.name, it.description)
            }
        }

    }
}