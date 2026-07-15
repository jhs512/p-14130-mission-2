package com.back.domain.wiseSaying.controller

import com.back.domain.wiseSaying.entity.WiseSaying
import com.back.domain.wiseSaying.service.WiseSayingService
import com.back.global.pagination.Page

object WiseSayingController {
    private val wiseSayingService = WiseSayingService

    fun createWiseSaying(content: String, author: String): String {
        val wiseSaying = wiseSayingService.createWiseSaying(content, author)

        return "${wiseSaying.id}번 명언이 등록되었습니다.";
    }

    fun getWiseSaying(id: Long): WiseSaying {
        try {
            return wiseSayingService.getWiseSaying(id)
        } catch (exception: NoSuchElementException) {
            throw exception
        }
    }

    fun getWiseSayings(pageNumber: Int, keywordType: String?, keyword: String?): Page<WiseSaying> {
        if (keywordType != null && keyword != null)
            return wiseSayingService.searchWiseSayings(pageNumber, keywordType, keyword)

        return wiseSayingService.getWiseSayings(pageNumber)
    }

    fun deleteWiseSaying(id: Long): String {
        try {
            wiseSayingService.deleteWiseSaying(id)
            return "${id}번 명언이 삭제되었습니다."
        } catch (exception: NoSuchElementException) {
            return "${id}번 명언은 존재하지 않습니다."
        }
    }

    fun updateWiseSaying(id: Long, content: String, author: String) {
        wiseSayingService.updateWiseSaying(id, content, author)
    }
}