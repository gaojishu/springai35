package com.example.ai.agent.service

import com.example.domain.repo.CaptchaRepo
import com.example.ai.agent.dto.res.captcha.CaptchaRes
import com.example.common.captcha.CaptchaFactory
import com.example.common.captcha.enum.CaptchaTypeEnum
import org.springframework.stereotype.Service

@Service
class CaptchaService(
    private val captchaRepository: CaptchaRepo,
    private val captchaFactory: CaptchaFactory
) {

    fun create(): CaptchaRes {
        val captchaDTO = captchaFactory.getProvider(CaptchaTypeEnum.HUTOOL).create()
        captchaRepository.save(captchaDTO.uuid, captchaDTO.code, 60 * 1000)
        return CaptchaRes(
            uuid = captchaDTO.uuid,
            imageBase64 = captchaDTO.imageBase64
        )
    }

    /**
     * 验证码校验
     * @param uuid 验证码 uuid
     * @param code 验证码
     * @return 是否验证成功
     */
    fun verify(uuid: String, code: String): Boolean {
        val captcha = captchaRepository.findByUuid(uuid)
        if (captcha == null) {
            return false
        }
        if (captcha != code) {
            return false
        }
        captchaRepository.delete(uuid)
        return true
    }
}