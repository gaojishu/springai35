层级	技术/工具	说明
核心语言	Kotlin	高效、协程友好，和 Spring Boot 完美结合
框架	Spring Boot / Spring AI	Spring AI 提供对大模型（OpenAI、通义、Gemini 等）的统一调用接口
云服务	阿里云（Alibaba Cloud）	用于云函数、消息队列（MQ）、对象存储（OSS）、RDS 等
工作流/调度	Temporal / Spring Scheduler	管理 Agent 任务的生命周期、异步执行和失败重试
数据库	PostgreSQL / MySQL	存储用户、上下文、Agent 状态等
缓存	Redis	上下文、缓存推理结果
通讯	gRPC / SSE / WebSocket	Agent 与业务服务或前端的交互
微服务框架	Spring Cloud / Dubbo	可选，适用于多 Agent 微服务架构


# thread
spring.threads.virtual.enabled=true

# pageable
spring.data.web.pageable.serialization-mode=via_dto


# database
spring.datasource.driver-class-name=org.postgresql.Driver
spring.datasource.url=jdbc:postgresql://localhost:5432/aiagent1
spring.datasource.username=postgres
spring.datasource.password=123321

# database pool
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.maximum-pool-size=100
spring.datasource.hikari.auto-commit=true
spring.datasource.hikari.idle-timeout=30000
spring.datasource.hikari.max-lifetime=1800000
spring.datasource.hikari.connection-timeout=30000
spring.datasource.hikari.validation-timeout=5000
spring.datasource.hikari.connection-test-query=SELECT version();

# jooq dev log
logging.level.org.jooq.tools.LoggerListener=DEBUG

# redis
spring.data.redis.host=localhost
spring.data.redis.port=6379
spring.data.redis.database=0
spring.data.redis.timeout=2000

# redis pool
spring.data.redis.lettuce.pool.max-active=8
spring.data.redis.lettuce.pool.max-wait=-1ms
spring.data.redis.lettuce.pool.max-idle=8
spring.data.redis.lettuce.pool.min-idle=0


# qwen




