package com.example.api.admin

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.example"])
class MainApplication

fun main(args: Array<String>) {
	runApplication<MainApplication>(*args)
}
