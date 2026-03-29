// api-work 模块   agent 工作台 ai 剧本，分镜头，文生图，问生视频 工作流
plugins {
    id("org.springframework.boot")
    kotlin("plugin.spring")
}
// 统一配置 mainClass
group = "com.example.ai.agent"
version = "0.0.1-SNAPSHOT"


dependencies {
    implementation(project(":domain"))
    implementation(project(":infrastructure"))

    implementation("com.example.common:xkl-captcha:1.0.0")
    implementation("com.example.common:xkl-response:1.0.0")

    implementation("org.springframework.boot:spring-boot-starter-webflux")



    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

    implementation("org.springframework.boot:spring-boot-starter-validation")












    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

}

tasks.test {
    useJUnitPlatform()
}
