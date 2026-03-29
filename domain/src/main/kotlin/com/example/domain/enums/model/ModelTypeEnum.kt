package com.example.domain.enums.model

import com.example.domain.dto.ValueLabel

enum class ModelTypeEnum(val value: String, val description: String) {
    TEXT("text","文本"),
    IMAGE("image","图片"),
    VIDEO("video","视频");


    companion object {
        private val map = ModelTypeEnum.entries.associateBy { it.value }

        fun fromValue(value: String): ModelTypeEnum {
            return map[value] ?: TEXT
        }

        fun getAllValueLabel(): List<ValueLabel<String>> {
            return ModelTypeEnum.entries.map {
                ValueLabel(it.name, it.description)
            }
        }

    }
}