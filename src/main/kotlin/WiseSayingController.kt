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

    fun getAllWiseSayings(cmd: String) {
        var keyWordType: String? = null
        var keyWord: String? = null
        var page = 1

        if ("keywordType" in cmd) {
            val splitCmd = cmd.split("&")
            keyWordType = splitCmd[0].split("=")[1]
            keyWord = splitCmd[1].split("=")[1]
            println("--------------------------")
            println("검색타입 : ${keyWordType}")
            println("검색어 : ${keyWord}")
            println("--------------------------")
        }

        if ("page" in cmd) {
            page = cmd.split("=")[1].toInt()
        }

        println("번호 / 작가 / 명언")
        println("--------------------------")
        val (wiseSayings, totalPage) = wiseSaingService.getAll(keyWordType, keyWord, page)
        if (wiseSayings.size > 0) {
            for (wiseSaying in wiseSayings) {
                println("${wiseSaying.id} / ${wiseSaying.content} / ${wiseSaying.writer}")
            }
            println("페이지 : [${page}] / ${totalPage}")
        } else {
            println("검색 결과가 없습니다.")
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