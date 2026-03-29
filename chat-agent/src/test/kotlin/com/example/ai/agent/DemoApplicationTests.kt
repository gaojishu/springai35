package com.example.ai.agent

import com.example.common.redis.service.RedisLockService
import com.example.domain.repo.CaptchaRepo
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class DemoApplicationTests {

    @Autowired
    lateinit var captchaRepo: CaptchaRepo
    @Autowired
    lateinit var redisLockService: RedisLockService

    @Test
    fun contextLoads() {
        println("hello world")
        captchaRepo.save("uuid", "code", 60)


    }

}
