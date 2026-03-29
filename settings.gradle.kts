rootProject.name = "demo"
pluginManagement {
    repositories {
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        gradlePluginPortal()
        mavenCentral()
    }
    plugins {
        kotlin("jvm") version "1.9.25"
        kotlin("plugin.spring") version "1.9.25"
        id("org.springframework.boot") version "3.5.12"
        id("io.spring.dependency-management") version "1.1.7"
    }
}

include(":chat-agent")
include(":domain")
include(":infrastructure")