package com.example.ai.agent.controller

import com.example.ai.agent.dto.req.chat.ChatStreamReq
import com.example.ai.agent.service.ChatService
import org.springframework.http.codec.ServerSentEvent
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Flux


@RestController
@RequestMapping("/chat")
class ChatController(
    private val chatService: ChatService
) {

    @PostMapping("/stream")
    fun stream(@RequestBody req: ChatStreamReq): Flux<ServerSentEvent<String>> {
        return chatService.stream(req)
    }

}