package com.example.domain.repo

interface CaptchaRepo {
    fun save(uuid: String, code: String, timeout: Long)
    fun findByUuid(uuid: String): String?
    fun delete(uuid: String)
}