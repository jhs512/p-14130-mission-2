package com.back.domain.wiseSaying.repository

import com.back.domain.wiseSaying.entity.WiseSaying
import com.back.global.pagination.Page
import com.back.global.pagination.PageRequest
import kotlin.math.ceil

object WiseSayingRepository {
    private val wiseSayings: MutableList<WiseSaying> = mutableListOf()
    private var counter = 1L

    fun findById(id: Long): WiseSaying? {
        return wiseSayings
            .find { it.id == id }
    }

    fun findByContentContainsOrderByIdDesc(keyword: String, pageRequest: PageRequest): Page<WiseSaying> {
        val filteredAndSortedWiseSayings = wiseSayings
            .filter { it.content.contains(keyword) }
            .asReversed()
        val pagedWiseSayings = filteredAndSortedWiseSayings
            .subList(
                pageRequest.page * pageRequest.size,
                (pageRequest.page * pageRequest.size + pageRequest.size).coerceAtMost(filteredAndSortedWiseSayings.size)
            )

        return Page(
            pageRequest.page,
            ceil(filteredAndSortedWiseSayings.size.toDouble() / pageRequest.size).toInt(),
            pagedWiseSayings
        )
    }

    fun findByAuthorContainsOrderByIdDesc(keyword: String, pageRequest: PageRequest): Page<WiseSaying> {
        val filteredAndSortedWiseSayings = wiseSayings
            .filter { it.author.contains(keyword) }
            .asReversed()
        val pagedWiseSayings = filteredAndSortedWiseSayings
            .subList(
                pageRequest.page * pageRequest.size,
                (pageRequest.page * pageRequest.size + pageRequest.size).coerceAtMost(filteredAndSortedWiseSayings.size)
            )

        return Page(
            pageRequest.page,
            ceil(filteredAndSortedWiseSayings.size.toDouble() / pageRequest.size).toInt(),
            pagedWiseSayings
        )
    }

    fun findByOrderByIdDesc(pageRequest: PageRequest): Page<WiseSaying> {
        val filteredAndSortedWiseSayings = wiseSayings
            .asReversed()
        val pagedWiseSayings = filteredAndSortedWiseSayings
            .subList(
                pageRequest.page * pageRequest.size,
                (pageRequest.page * pageRequest.size + pageRequest.size).coerceAtMost(filteredAndSortedWiseSayings.size)
            )

        return Page(
            pageRequest.page,
            ceil(filteredAndSortedWiseSayings.size.toDouble() / pageRequest.size).toInt(),
            pagedWiseSayings
        )
    }

    fun save(wiseSaying: WiseSaying): WiseSaying {
        if (wiseSaying.id == null) {
            wiseSaying.id = counter++
            wiseSayings.add(wiseSaying)
            return wiseSaying
        }

        for (i in 0 until wiseSayings.size) {
            if (wiseSayings[i].id != wiseSaying.id) continue
            wiseSayings[i] = wiseSaying
            return wiseSaying
        }

        throw NoSuchElementException("WiseSaying was not saved.")
    }

    fun delete(wiseSaying: WiseSaying) {
        var index = -1;
        for (i in 0 until wiseSayings.size) {
            if (wiseSayings[i].id == wiseSaying.id) index = i
        }

        if (index == -1) throw NoSuchElementException("WiseSaying was not deleted.")

        wiseSayings.removeAt(index)
    }
}