package com.ll.wiseSaying

class WiseSayingService {
    private val wiseSayingRepository = WiseSayingRepository()

    fun createWiseSaying(content: String, author: String): WiseSaying {
        return wiseSayingRepository.save(WiseSaying(content, author))
    }

    fun getWiseSaying(id: Long): WiseSaying {
        return wiseSayingRepository.findById(id) ?: throw NoSuchElementException()
    }

    fun getWiseSayings(keywordType: String, keyword: String): List<WiseSaying> {
        return when (keywordType) {
            "content" -> wiseSayingRepository.findByContentContainsOrderByIdDesc(keyword)
            "author" -> wiseSayingRepository.findByAuthorContainsOrderByIdDesc(keyword)
            else -> wiseSayingRepository.findByOrderByIdDesc()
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