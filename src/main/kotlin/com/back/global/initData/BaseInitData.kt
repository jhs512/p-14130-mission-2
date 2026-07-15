package com.back.global.initData

import com.back.domain.wiseSaying.service.WiseSayingService

object BaseInitData {
    private val wiseSayingService = WiseSayingService

    init {
        for (i in 1..10) {
            wiseSayingService.createWiseSaying("명언 $i", "작자미상 $i")
        }
    }
}