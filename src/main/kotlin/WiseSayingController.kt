package com

import java.util.Scanner

class WiseSayingController(
    private val wiseSaingService: WiseSaingService
) {
    fun saveWiseSaying(scanner: Scanner) {
        print("명언 : ")
        val content = scanner.nextLine().trim()
        print("작가: ")
        val writer = scanner.nextLine().trim()
        val createNumber = wiseSaingService.save(content, writer)
        println("${createNumber}번 명언이 등록되었습니다. ")
    }

    fun getAllWiseSayings() {
        println("번호 / 작가 / 명언")
        println("--------------------------")
        val wiseSayings = wiseSaingService.getAll()
        for (wiseSaying in wiseSayings) {
            println("${wiseSaying.id} / ${wiseSaying.content} / ${wiseSaying.writer}")
        }
    }

    fun deleteWiseSaying(cmd: String) {
        val checkId = cmd.split("=")[1].toInt()
        val find = wiseSaingService.findById(checkId)
        if (find !=null) {
            wiseSaingService.deleteById(find)
            println("${checkId}번 명언이 삭제되었습니다.")
        } else {
            println("${checkId}번 명언은 존재하지 않습니다.")
        }
    }

    fun modifyWiseSaying(scanner: Scanner, cmd: String) {
        val checkId = cmd.split("=")[1].toInt()
        val find = wiseSaingService.findById(checkId)
        if (find !=null) {
            println("명언(기존): ${find.content}")
            print("명언 : ")
            val content = scanner.nextLine().trim()

            println("작가(기존): ${find.writer}")
            print("작가: ")
            val writer = scanner.nextLine().trim()
            wiseSaingService.modifyById(find, content, writer)
        } else {
            println("${checkId}번 명언은 존재하지 않습니다.")
        }
    }
}