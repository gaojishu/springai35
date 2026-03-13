plugins {
    id("org.springframework.boot")
    kotlin("plugin.spring")
}
// 统一配置 mainClass
group = "com.example.api.admin"
version = "0.0.1-SNAPSHOT"

dependencies {

    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation(project(":common:redis"))

        implementation("org.springframework.boot:spring-boot-starter-data-redis")

        // Source: https://mvnrepository.com/artifact/com.fasterxml.jackson.module/jackson-module-kotlin
        implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

}

tasks.test {
    useJUnitPlatform()
}
