package com.ll

import java.util.Scanner

class WiseSaying(val id: Long, var content: String, var author: String)

fun main() {
    val scanner = Scanner(System.`in`)
    val wiseSayings: MutableList<WiseSaying> = mutableListOf()
    var counter = 1L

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

                wiseSayings.add(WiseSaying(counter, content, author))

                println("${counter++}번 명언이 등록되었습니다.")
            }

            "목록" -> {
                println("번호 / 작가 / 명언")
                println("----------------------")
                for (i in wiseSayings.size - 1 downTo 0) {
                    println("${wiseSayings[i].id} / ${wiseSayings[i].author} / ${wiseSayings[i].content}")
                }
            }

            "삭제" -> {
                val id = inputs[1].toLong()
                var index = -1

                for (i in 0 until wiseSayings.size) {
                    if (wiseSayings[i].id == id) index = i
                }

                if (index == -1) {
                    println("${id}번 명언은 존재하지 않습니다.")
                    continue
                }

                wiseSayings.removeAt(index)

                println("${id}번 명언이 삭제되었습니다.")
            }

            "수정" -> {
                val id = inputs[1].toLong()
                var index = -1

                for (i in 0 until wiseSayings.size) {
                    if (wiseSayings[i].id == id) index = i
                }

                if (index == -1) {
                    println("${id}번 명언은 존재하지 않습니다.")
                    continue
                }

                println("명언(기존) : ${wiseSayings[index].content}")
                print("명언 : ")
                wiseSayings[index].content = scanner.nextLine()

                println("작가(기존) : ${wiseSayings[index].author}")
                print("작가 : ")
                wiseSayings[index].author = scanner.nextLine()
            }
        }
    }
}