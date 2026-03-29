import org.jooq.meta.jaxb.ForcedType

object JooqConfig {
    val forcedTypes = listOf(
        ForcedType().apply {
            userType = "com.example.domain.enums.model.ModelTypeEnum"
            converter = "com.example.domain.converter.model.ModelTypeConverter"
            includeExpression = "model\\.type"
            includeTypes = "varchar"
        },
        ForcedType().apply {
            userType = "com.example.domain.enums.model.ModelProviderEnum"
            converter = "com.example.domain.converter.model.ModelProviderConverter"
            includeExpression = "model\\.provider"
            includeTypes = "varchar"
        },
        ForcedType().apply {
            userType = "com.example.domain.enums.model.ModelIsEnabledEnum"
            converter = "com.example.domain.converter.model.ModelIsEnabledConverter"
            includeExpression = "model\\.is_enabled"
            includeTypes = "bool"
        },
    )
}
