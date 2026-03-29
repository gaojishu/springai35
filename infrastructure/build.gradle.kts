plugins {
    `java-library` // 必须添加这个插件才能使用 api 关键字
    id("jooq-conventions")
}
sourceSets.main {
    kotlin.srcDir("build/generated-sources/jooq")
}

dependencies{
    api("com.example.common:xkl-redis:1.0.8")


    implementation(project(":domain"))
    implementation("org.springframework.boot:spring-boot-starter")


    //数据库
    runtimeOnly("org.postgresql:postgresql")

    //数据库迁移
    implementation("org.flywaydb:flyway-core")
    runtimeOnly("org.flywaydb:flyway-database-postgresql")


    api("org.springframework.ai:spring-ai-client-chat")
    implementation("org.springframework.ai:spring-ai-openai")
    implementation("org.springframework.ai:spring-ai-pgvector-store")

}