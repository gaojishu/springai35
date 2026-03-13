package com.example.common.captcha.provider

import com.example.common.captcha.dto.CaptchaDTO

interface CaptchaProvider {
    fun createCaptcha(): CaptchaDTO
}