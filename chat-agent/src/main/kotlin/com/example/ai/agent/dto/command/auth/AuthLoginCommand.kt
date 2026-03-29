package com.example.ai.agent.dto.command.auth

import com.example.ai.agent.dto.req.auth.AuthLoginReq

data class AuthLoginCommand(
    val username: String,
    val password: String,
    val captchaCode: String,
    val captchaUuid: String
)
// 直接写在类定义下方（顶级函数）
fun AuthLoginReq.toCommand() = AuthLoginCommand(
    username = this.username!!,
    password = this.password!!,
    captchaCode = this.captchaCode!!,
    captchaUuid = this.captchaUuid!!
)