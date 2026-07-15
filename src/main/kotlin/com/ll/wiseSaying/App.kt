package com.ll.wiseSaying

import java.util.Scanner

object App {
    fun run() {
        val scanner = Scanner(System.`in`)

        val wiseSayingController = WiseSayingController()

        println("== 명언 앱 ==")

        while (true) {
            print("명령) ")
            val inputs = scanner.nextLine().split("?id=")
            val command = inputs[0]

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
                    println("번호 / 작가 / 명언")
                    println("----------------------")

                    wiseSayingController.getWiseSayings().forEach {
                        println("${it.id} / ${it.author} / ${it.content}")
                    }
                }

                "삭제" -> {
                    val id = inputs[1].toLong()

                    println(wiseSayingController.deleteWiseSaying(id))
                }

                "수정" -> {
                    val id = inputs[1].toLong()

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