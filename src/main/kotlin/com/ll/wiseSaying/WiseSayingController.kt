package com.ll.wiseSaying

class WiseSayingController {
    private val wiseSayingService = WiseSayingService()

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

    fun getWiseSayings(keywordType: String, keyword: String): List<WiseSaying> {
        return wiseSayingService.getWiseSayings(keywordType, keyword)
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