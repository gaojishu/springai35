// buildSrc/build.gradle.kts
plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
    mavenCentral()
    maven { url = uri("https://maven.aliyun.com/repository/public") }
}



dependencies {
    implementation(kotlin("allopen"))

    // 1. Flyway 插件及其驱动 (用于执行 flywayMigrate)
    implementation(libs.flyway.gradle.plugin)
    runtimeOnly(libs.flyway.database.postgresql)

    implementation(libs.postgresql)

    // 2. jOOQ 插件及其代码生成核心
    implementation(libs.jooq.codegen)
    implementation(libs.jooq.codegen.gradle)
    implementation(libs.jooq.meta)
}

