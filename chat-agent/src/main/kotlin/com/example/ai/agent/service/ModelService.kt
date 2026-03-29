package com.example.ai.agent.service

import com.example.ai.agent.dto.res.model.ModelRes
import com.example.domain.enums.model.ModelIsEnabledEnum
import com.example.domain.enums.model.ModelTypeEnum
import com.example.domain.exception.BusinessException
import com.example.domain.model.ModelModel
import infrastructure.persistence.jooq.gen.tables.references.MODEL
import org.jooq.DSLContext
import org.springframework.stereotype.Service

@Service
class ModelService(
    private val dsl: DSLContext
) {
    fun selectByCode(code: String): ModelModel {
        val model = dsl.selectFrom(MODEL)
            .where(MODEL.TYPE.eq(ModelTypeEnum.TEXT))
            .and(MODEL.IS_ENABLED.eq(ModelIsEnabledEnum.ENABLED))
            .and(MODEL.CODE.eq(code))
            .fetchOptional()
            .map { it.into(ModelModel::class.java) }
            .orElseThrow { BusinessException("不支持此模型") }

        return model
    }

    fun selectAll(): List<ModelRes>{
        return dsl.selectFrom(MODEL)
            .where(MODEL.TYPE.eq(ModelTypeEnum.TEXT))
            .fetchInto(ModelRes::class.java)
    }
}