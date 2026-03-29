package com.example.domain.converter.model

import com.example.domain.enums.model.ModelIsEnabledEnum
import org.jooq.impl.AbstractConverter

class ModelIsEnabledConverter : AbstractConverter<Boolean, ModelIsEnabledEnum>(
    Boolean::class.javaObjectType,
    ModelIsEnabledEnum::class.java
) {
    override fun from(db: Boolean?): ModelIsEnabledEnum? = db?.let { ModelIsEnabledEnum.fromValue(it) }
    override fun to(enum: ModelIsEnabledEnum?): Boolean? = enum?.value
}
