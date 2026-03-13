package com.example.api.admin

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.data.redis.core.RedisTemplate

@SpringBootTest
class DemoApplicationTests {
	@Autowired
	private lateinit var redisTemplate: RedisTemplate<String, Any>  // 注入 RedisTemplate

	@Test
	fun contextLoads() {
		redisTemplate.opsForValue().set("test", mapOf<String, String>(
			"name" to "张三",
			 "age" to "18"
		))
	}

}
