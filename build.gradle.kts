//根目录 build.gradle.kts
plugins {
	kotlin("jvm") apply false
	kotlin("plugin.spring") apply false
	id("org.springframework.boot") apply false
	id("io.spring.dependency-management") apply false
}

allprojects {
	repositories {
		maven {
			credentials {
				username = project.findProperty("codeup.maven.username") as String? ?: ""
				password = project.findProperty("codeup.maven.password") as String? ?: ""
			}
			url = uri("https://packages.aliyun.com/688503dbe94e043d2d0f969c/maven/repo-pxpmm")
		}
		maven {
			url = uri("https://maven.aliyun.com/repository/public/")
		}
		maven { url = uri("https://repo.spring.io") }
	}

}

subprojects {
	apply(plugin = "org.jetbrains.kotlin.jvm")
	apply(plugin = "org.jetbrains.kotlin.plugin.spring")
	apply(plugin = "io.spring.dependency-management")
	val springBootVersion = rootProject.libs.versions.spring.boot.get()
	val jacksonVersion = rootProject.libs.versions.jackson.get()
	val jooqVersion = rootProject.libs.versions.jooq.get()

	dependencies {

	}

	extensions.configure<io.spring.gradle.dependencymanagement.dsl.DependencyManagementExtension> {
		imports {
			mavenBom("org.springframework.boot:spring-boot-dependencies:${springBootVersion}")
			mavenBom("com.fasterxml.jackson:jackson-bom:${jacksonVersion}")
			mavenBom("org.jooq:jooq-bom:${jooqVersion}")
			mavenBom("org.springframework.ai:spring-ai-bom:1.1.3")
		}
	}


}

// 禁用根项目打包
tasks.withType<Jar> {
	enabled = false
}