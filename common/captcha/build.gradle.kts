plugins {
    kotlin("jvm")
    kotlin("plugin.spring")
}


// 基础设施
dependencies {
    implementation("org.springframework.boot:spring-boot-starter")

    // 图形验证码
    implementation("cn.hutool:hutool-captcha:5.8.43")
}

