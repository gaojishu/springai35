package com.example.domain.converter.model

import com.example.domain.enums.model.ModelTypeEnum
import org.jooq.impl.AbstractConverter

class ModelTypeConverter : AbstractConverter<String, ModelTypeEnum>(
    String::class.javaObjectType,
    ModelTypeEnum::class.java
) {
    override fun from(db: String?): ModelTypeEnum? = db?.let { ModelTypeEnum.fromValue(it) }
    override fun to(enum: ModelTypeEnum?): String? = enum?.value
}
