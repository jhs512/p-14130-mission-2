package com

import WiseSayingRepository
import java.util.Scanner

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //spring이 직접 주입안해주니.. 우선 내가 직접 주입??
    val wiseSayingRepository = WiseSayingRepository()
    val wiseSaingService = WiseSaingService(wiseSayingRepository)
    val wiseSayingController = WiseSayingController(wiseSaingService)

    println("==명언 앱 시작 ==")

    val scanner = Scanner(System.`in`)

    while (true) {
        print("명령: ")

        val cmd = scanner.nextLine().trim()

        if (cmd == "등록") {
            wiseSayingController.saveWiseSaying(scanner)
        } else if ("목록" in cmd) {
            wiseSayingController.getAllWiseSayings(cmd)
        } else if ("삭제" in cmd) {
            wiseSayingController.deleteWiseSaying(cmd)
        } else if ("수정" in cmd) {
            wiseSayingController.modifyWiseSaying(scanner, cmd)
        }

        if (cmd == "종료") break
    }
}