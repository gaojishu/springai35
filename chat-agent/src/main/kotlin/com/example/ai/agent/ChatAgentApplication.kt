package com.example.ai.agent

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.example"])
class ChatAgentApplication

fun main(args: Array<String>) {
	runApplication<ChatAgentApplication>(*args)
}
