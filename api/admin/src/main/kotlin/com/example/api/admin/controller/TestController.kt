package com.example.api.admin.controller

import org.springframework.data.redis.core.RedisTemplate

class TestController(
    private val redisTemplate: RedisTemplate<String, String>
) {

}