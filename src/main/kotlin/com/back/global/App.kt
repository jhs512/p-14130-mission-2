package com.back.global

import com.back.domain.wiseSaying.controller.WiseSayingController
import com.back.domain.wiseSaying.entity.WiseSaying
import com.back.global.initData.BaseInitData
import java.util.Scanner

object App {
    fun run() {
        val scanner = Scanner(System.`in`)

        val wiseSayingController = WiseSayingController

        println("== 명언 앱 ==")

        BaseInitData

        while (true) {
            print("명령) ")
            val inputs = scanner.nextLine().split("?")
            val command = inputs[0]
            val parameters = mutableMapOf<String, String>()
            if (inputs.size > 1) {
                inputs[1].split("&").forEach {
                    val keyAndValue = it.split("=")
                    parameters[keyAndValue[0]] = keyAndValue[1]
                }
            }

            when (command) {
                "종료" -> {
                    return
                }

                "등록" -> {
                    print("명언 : ")
                    val content = scanner.nextLine()
                    print("작가 : ")
                    val author = scanner.nextLine()

                    println(wiseSayingController.createWiseSaying(content, author))
                }

                "목록" -> {
                    val pageNumber = parameters["page"]?.toInt() ?: 1;
                    val keywordType = parameters["keywordType"]
                    val keyword = parameters["keyword"]

                    if (keywordType != null && keyword != null) {
                        println("----------------------")
                        println("검색타입 : $keywordType")
                        println("검색어 : $keyword")
                        println("----------------------")
                    }

                    println("번호 / 작가 / 명언")
                    println("----------------------")
                    val page = wiseSayingController.getWiseSayings(pageNumber, keywordType, keyword)
                    page.data.forEach {
                        println("${it.id} / ${it.author} / ${it.content}")
                    }
                    println("----------------------")
                    println("페이지 : [${page.page + 1}] / ${page.count}")
                }

                "삭제" -> {
                    val id = parameters["id"]?.toLong() ?: continue

                    println(wiseSayingController.deleteWiseSaying(id))
                }

                "수정" -> {
                    val id = parameters["id"]?.toLong() ?: continue

                    lateinit var wiseSaying: WiseSaying
                    try {
                        wiseSaying = wiseSayingController.getWiseSaying(id)
                    } catch (exception: NoSuchElementException) {
                        println("${id}번 명언은 존재하지 않습니다.")
                        continue
                    }

                    println("명언(기존) : ${wiseSaying.content}")
                    print("명언 : ")
                    val content = scanner.nextLine()

                    println("작가(기존) : ${wiseSaying.author}")
                    print("작가 : ")
                    val author = scanner.nextLine()

                    wiseSayingController.updateWiseSaying(id, content, author)
                }
            }
        }
    }
}