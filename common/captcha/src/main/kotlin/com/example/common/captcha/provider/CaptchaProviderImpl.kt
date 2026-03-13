package com.example.common.captcha.provider

import cn.hutool.captcha.CaptchaUtil
import com.example.common.captcha.dto.CaptchaDTO
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class CaptchaProviderImpl(): CaptchaProvider {
    override fun createCaptcha(): CaptchaDTO {
        val uuid = UUID.randomUUID().toString()
        // 使用 Hutool 生成验证码对象
        val captcha = CaptchaUtil.createGifCaptcha(100, 40, 4)

        return CaptchaDTO(uuid, captcha.imageBase64Data)
    }


}
