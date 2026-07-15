package com

import WiseSayingRepository

class WiseSaingService(
    private val wiseSayingRepository: WiseSayingRepository
) {
    fun save(content: String, writer: String): Int {
        val createNum = wiseSayingRepository.save(content, writer)
        return createNum
    }

    fun getAll(keyWordType: String?, keyWord: String?, page: Int): Pair<List<WiseSaying>, Int> {
        val pageSize = 5
        val wiseSayings = wiseSayingRepository.getList(keyWordType, keyWord)
        val paged = wiseSayings.reversed()
            .drop((page - 1) * pageSize)   // 앞에서 5개 건너뛰고
            .take(pageSize)

        val totalPages = (wiseSayings.size + pageSize - 1) / pageSize
        return Pair(paged, totalPages)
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