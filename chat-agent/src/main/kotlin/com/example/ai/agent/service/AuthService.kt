package com.example.ai.agent.service

import com.example.domain.exception.BusinessException
import com.example.ai.agent.dto.command.auth.toCommand
import com.example.ai.agent.dto.req.auth.AuthLoginReq

class AuthService(
    private val captchaService: CaptchaService,
) {
    fun login(req: AuthLoginReq): String {
        val command = req.toCommand()

        val isValid = captchaService.verify(
            uuid = command.captchaUuid,
            code = command.captchaCode
        )

        if (!isValid) {
            throw BusinessException("验证码错误")
        }
        return "login"
    }
}