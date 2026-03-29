package com.example.infrastructure.persistence.redis

import com.example.common.redis.repository.RedisRepository
import com.example.domain.repo.CaptchaRepo
import org.springframework.stereotype.Repository

@Repository
class RedisCaptchaRepo(
    private val redis: RedisRepository
) : CaptchaRepo {

    private val prefix = "app:captcha:"

    override fun save(uuid: String, code: String, timeout: Long) {
        redis.set("$prefix$uuid", code, timeout)
    }

    override fun findByUuid(uuid: String): String? {
        return redis.get<String>("$prefix$uuid")
    }

    override fun delete(id: String) {
        redis.delete("$prefix$id")
    }
}
