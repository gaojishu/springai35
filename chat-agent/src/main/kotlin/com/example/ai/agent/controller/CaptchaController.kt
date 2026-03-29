package com.example.ai.agent.controller

import com.example.ai.agent.dto.res.captcha.CaptchaRes
import com.example.ai.agent.service.CaptchaService
import com.example.common.xkl.response.dto.ApiResult
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/captcha")
class CaptchaController(
    private val captchaService: CaptchaService
) {
    @GetMapping("/create")
    fun create(): ApiResult<CaptchaRes> {
        val captchaRes = captchaService.create()

        return ApiResult.ok<CaptchaRes>().data(captchaRes)
    }
}