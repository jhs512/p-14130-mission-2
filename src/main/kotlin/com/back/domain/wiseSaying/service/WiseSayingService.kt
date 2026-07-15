package com.back.domain.wiseSaying.service

import com.back.domain.wiseSaying.entity.WiseSaying
import com.back.domain.wiseSaying.repository.WiseSayingRepository
import com.back.global.pagination.Page
import com.back.global.pagination.PageRequest

object WiseSayingService {
    private val wiseSayingRepository = WiseSayingRepository

    fun createWiseSaying(content: String, author: String): WiseSaying {
        return wiseSayingRepository.save(WiseSaying(content, author))
    }

    fun getWiseSaying(id: Long): WiseSaying {
        return wiseSayingRepository.findById(id) ?: throw NoSuchElementException()
    }

    fun getWiseSayings(pageNumber: Int = 1): Page<WiseSaying> {
        return wiseSayingRepository.findByOrderByIdDesc(
            PageRequest(pageNumber - 1, 5)
        )
    }

    fun searchWiseSayings(pageNumber: Int = 1, keywordType: String, keyword: String): Page<WiseSaying> {
        return when (keywordType) {
            "content" -> wiseSayingRepository.findByContentContainsOrderByIdDesc(
                keyword,
                PageRequest(pageNumber - 1, 5)
            )

            "author" -> wiseSayingRepository.findByAuthorContainsOrderByIdDesc(
                keyword,
                PageRequest(pageNumber - 1, 5)
            )

            else -> wiseSayingRepository.findByOrderByIdDesc(
                PageRequest(pageNumber - 1, 5)
            )
        }
    }

    fun deleteWiseSaying(id: Long) {
        wiseSayingRepository.delete(getWiseSaying(id))
    }

    fun updateWiseSaying(id: Long, content: String, author: String) {
        val wiseSaying = getWiseSaying(id)
        wiseSaying.content = content
        wiseSaying.author = author

        wiseSayingRepository.save(wiseSaying)
    }
}