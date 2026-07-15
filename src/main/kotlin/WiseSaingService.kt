package com

import WiseSayingRepository

class WiseSaingService(
    private val wiseSayingRepository: WiseSayingRepository
) {
    fun save(content: String, writer: String): Int {
        val createNum = wiseSayingRepository.save(content, writer)
        return createNum
    }

    fun getAll(): List<WiseSaying> {
        return wiseSayingRepository.getList()
    }

    fun findById(checkId: Int): WiseSaying? {
        return wiseSayingRepository.findById(checkId)
    }

    fun modifyById(wiseSaying: WiseSaying, writer: String, content: String) {
        wiseSaying.update(content, writer)
    }

    fun deleteById(wiseSaying: WiseSaying,) {
        wiseSayingRepository.delete(wiseSaying)
    }
}