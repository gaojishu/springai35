package com.example.domain.converter.model

import com.example.domain.enums.model.ModelProviderEnum
import org.jooq.impl.AbstractConverter

class ModelProviderConverter : AbstractConverter<String, ModelProviderEnum>(
    String::class.javaObjectType,
    ModelProviderEnum::class.java
) {
    override fun from(db: String?): ModelProviderEnum? = db?.let { ModelProviderEnum.fromValue(it) }
    override fun to(enum: ModelProviderEnum?): String? = enum?.value
}
